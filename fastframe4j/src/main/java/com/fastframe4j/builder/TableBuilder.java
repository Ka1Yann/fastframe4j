package com.fastframe4j.builder;

import com.fastframe4j.bean.Constants;
import com.fastframe4j.utils.PropertiesUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

public class TableBuilder {
    private static final Logger logger = LoggerFactory.getLogger(TableBuilder.class);
    private static Connection conn = null;

    /**
     * 在静态代码块中初始化connection
     */
    static {
        String driverName = PropertiesUtil.getProperties(Constants.DATABASE_DRIVER_NAME);
        String url = PropertiesUtil.getProperties(Constants.DATABASE_URL);
        String username = PropertiesUtil.getProperties(Constants.DATABASE_USERNAME);
        String password = PropertiesUtil.getProperties(Constants.DATABASE_PASSWORD);
        try {
            Class.forName(driverName);
            conn = DriverManager.getConnection(url, username, password);
        } catch (Exception e) {
            logger.error("数据库连接失败", e);
        }
    }

    public void getTables() {
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        try {
            statement = conn.prepareStatement(Constants.SHOW_TABLE_STATUS);
            resultSet = statement.executeQuery();
            while (resultSet.next()) {
                String tableName = resultSet.getString(Constants.TABLE_NAME);
                String comment = resultSet.getString(Constants.TABLE_COMMENT);
                logger.info("table_name = {}, table_comment = {}", tableName, comment);
            }
        } catch (SQLException e) {
            logger.error("读取表信息SQL执行失败", e);
        } finally {
            if (conn != null) {
                try {conn.close();} catch (SQLException e) {logger.error(e.getMessage(), e);}
            }
            if (statement != null) {
                try {statement.close();} catch (Exception e) {logger.error(e.getMessage(), e);}
            }
            if (resultSet != null) {
                try {resultSet.close();} catch (SQLException e) {logger.error(e.getMessage(), e);}
            }
        }
    }


}
