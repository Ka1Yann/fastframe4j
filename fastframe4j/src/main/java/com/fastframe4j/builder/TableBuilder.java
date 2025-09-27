package com.fastframe4j.builder;

import com.alibaba.fastjson2.JSON;
import com.fastframe4j.bean.Constants;
import com.fastframe4j.bean.FieldInfo;
import com.fastframe4j.bean.TableInfo;
import com.fastframe4j.utils.StringTools;
import org.apache.commons.lang3.ArrayUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TableBuilder {
    private static final Logger logger = LoggerFactory.getLogger(TableBuilder.class);
    private static Connection conn = null;

    /**
     * 在静态代码块中初始化connection
     */
    static {
        String driverName = Constants.DATABASE_DRIVER_NAME;
        String url = Constants.DATABASE_URL;
        String username = Constants.DATABASE_USERNAME;
        String password = Constants.DATABASE_PASSWORD;
        try {
            Class.forName(driverName);
            conn = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            logger.error("数据库连接失败", e);
        }
    }

    /**
     * 获取所有表信息
     * @return 所有表信息
     */
    public List<TableInfo> getTables() {
        PreparedStatement statement = null;
        ResultSet tableResult = null;
        try {
            statement = conn.prepareStatement(Constants.SQL_SHOW_TABLE_STATUS);
            tableResult = statement.executeQuery();
            List<TableInfo> tableInfoList = new ArrayList<>();

            //遍历表信息结果集  为每张表都保存TableInfo
            while (tableResult.next()) {
                /**
                 * 封装table info信息
                 */
                String tableName = tableResult.getString(Constants.FIELD_TABLE_NAME);
                String comment = tableResult.getString(Constants.FIELD_TABLE_COMMENT);
                String beanName = tableName;
                if (Constants.TABLE_PREFIX_IGNORE) beanName = beanName.substring(beanName.indexOf("_") + 1);
                beanName = StringTools.toCamelCase(beanName);

                TableInfo tableInfo = new TableInfo();
                tableInfo.setTableName(tableName);
                tableInfo.setComment(comment);
                tableInfo.setBeanName(beanName);
                tableInfo.setQueryBeanName(beanName + Constants.QUERY_BEAN_SUFFIX);
                tableInfo.setHaveDateTime(false);
                tableInfo.setHaveDate(false);
                tableInfo.setHaveBigDecimal(false);

                /**
                 * 获取表字段信息
                 * @param fieldMap: 维护字段名 与 字段信息的对应关系, 方便后续获取索引 index 信息
                 */
                Map<String, FieldInfo> fieldMap = new HashMap<>();
                tableInfo.setFieldList(getTableFields(tableInfo, fieldMap));

                /**
                 * 获取表索引信息
                 */
                tableInfo.setKeyIndexMap(getTableIndex(tableName, fieldMap));

                tableInfoList.add(tableInfo);
            }
            return tableInfoList;
        } catch (SQLException e) {
            logger.error("读取表信息SQL执行失败", e);
            throw new RuntimeException("读取表信息SQL执行失败");
        } finally {
            //关闭时倒着关
            close(statement, tableResult);
            if (conn != null) {
                try {
                    conn.close();
                } catch (SQLException e) {
                    logger.error(e.getMessage(), e);
                }
            }
        }
    }

    /**
     * 查找出 表中所有的字段信息，并保存到TableInfo
     * @param tableInfo 表信息
     * @param fieldMap 保存有字段信息的map
     * @return 表中所有的字段信息
     */
    public List<FieldInfo> getTableFields(TableInfo tableInfo, Map<String, FieldInfo> fieldMap) {
        PreparedStatement statement = null;
        ResultSet fieldResult = null;
        try {
            statement = conn.prepareStatement(Constants.SQL_SHOW_FULL_FIELDS_FROM_table + tableInfo.getTableName());
            fieldResult = statement.executeQuery();
            List<FieldInfo> fieldInfoList = new ArrayList<>();

            //遍历字段信息结果集  为每个字段保存到字段列表
            while (fieldResult.next()) {
                /**
                 * 封装field info信息
                 */
                String fieldName = fieldResult.getString(Constants.FIELD_FIELD);
                String type = fieldResult.getString(Constants.FIELD_TYPE);
                String extra = fieldResult.getString(Constants.FIELD_EXTRA);
                String comment = fieldResult.getString(Constants.FIELD_COMMENT);

                String beanFieldName = StringTools.toCamelCase(fieldName, false);
                type = type.contains("(") ? type.substring(0, type.indexOf("(")) : type;
                String javaType = StringTools.convert2JavaType(type);

                FieldInfo fieldInfo = new FieldInfo();
                fieldInfo.setFieldName(fieldName);
                fieldInfo.setComment(comment);
                fieldInfo.setAutoIncrement(extra.contains(Constants.KEY_AUTO_INCREMENT));
                fieldInfo.setSqlType(type);
                fieldInfo.setJavaType(javaType);
                fieldInfo.setBeanFieldName(beanFieldName);

                if (ArrayUtils.contains(Constants.SQL_DECIMAL_TYPE, type)) {
                    tableInfo.setHaveBigDecimal(true);
                }
                if (ArrayUtils.contains(Constants.SQL_DATE_TYPE, type)) {
                    tableInfo.setHaveDate(true);
                }
                if (ArrayUtils.contains(Constants.SQL_DATE_TIME_TYPE, type)) {
                    tableInfo.setHaveDateTime(true);
                }

                fieldMap.put(fieldName, fieldInfo);
                fieldInfoList.add(fieldInfo);
            }
            return fieldInfoList;
        } catch (SQLException e) {
            logger.error("读取字段信息SQL执行失败", e);
            throw new RuntimeException("读取字段信息SQL执行失败");
        } finally {
            close(statement, fieldResult);
        }
    }

    /**
     * 建立起 索引-索引对应列信息 之间的映射关系
     * @param tableName 表名
     * @param fieldMap 保存有字段信息的map
     * @return 索引-索引对应列信息map
     */
    public Map<String, List<FieldInfo>> getTableIndex(String tableName, Map<String, FieldInfo> fieldMap) {
        PreparedStatement statement = null;
        ResultSet indexSet = null;
        try {
            statement = conn.prepareStatement(Constants.SQL_SHOW_INDEX_FROM_table + tableName);
            indexSet = statement.executeQuery();
            Map<String, List<FieldInfo>> keyIndexMap = new HashMap<>();
            while (indexSet.next()) {
                String keyName = indexSet.getString(Constants.FIELD_KEY_NAME);
                String columnName = indexSet.getString(Constants.FIELD_COLUMN_NAME);
                int nonUnique = indexSet.getInt(Constants.FIELD_NON_UNIQUE);
                if (nonUnique == 0) {//唯一索引
                    //当不存在时 创建新的list并add
                    keyIndexMap
                            .computeIfAbsent(keyName, k -> new ArrayList<>())
                            .add(fieldMap.get(columnName));
                }
            }
            return keyIndexMap;
        } catch (Exception e) {
            logger.error("读取索引信息SQL执行失败");
            throw new RuntimeException("读取字段信息SQL执行失败");
        } finally {
            close(statement, indexSet);
        }
    }

    /**
     * close the ResultMap, PreparedStatement.
     * @param statement PreparedStatement
     * @param tableResult ResultMap
     */
    private void close(PreparedStatement statement, ResultSet tableResult) {
        if (tableResult != null) {
            try {
                tableResult.close();
            } catch (SQLException e) {
                logger.error(e.getMessage(), e);
            }
        }
        if (statement != null) {
            try {
                statement.close();
            } catch (Exception e) {
                logger.error(e.getMessage(), e);
            }
        }
    }
}
