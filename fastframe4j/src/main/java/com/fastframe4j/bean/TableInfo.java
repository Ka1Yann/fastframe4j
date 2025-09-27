package com.fastframe4j.bean;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 记录 数据库表 与Java中的 实体类bean 的对应关系
 */
public class TableInfo {
    /**
     * 数据库表名
     */
    private String tableName;

    /**
     * 实体类bean名称
     */
    private String beanName;

    /**
     * 辅助查询bean的名称
     */
    private String queryBeanName;

    /**
     * 表的注释
     */
    private String comment;

    /**
     * 表中的字段信息列表
     */
    private List<FieldInfo> fieldList;

    /**
     * 唯一索引集合, 按顺序
     */
    private Map<String, List<FieldInfo>> keyIndexMap = new LinkedHashMap<>();

    /**
     * 是否有Date类型的字段
     */
    private Boolean haveDate;

    /**
     * 是否有DateTime类型的字段
     */
    private Boolean haveDateTime;

    /**
     * 是否有BigDecimal类型的字段
     */
    private Boolean haveBigDecimal;

    /**
     * 源表名(分表场景)
     */
    private String sourceTableName;

    public String getSourceTableName() {
        return sourceTableName;
    }

    public void setSourceTableName(String sourceTableName) {
        this.sourceTableName = sourceTableName;
    }

    public Boolean getHaveBigDecimal() {
        return haveBigDecimal;
    }

    public void setHaveBigDecimal(Boolean haveBigDecimal) {
        this.haveBigDecimal = haveBigDecimal;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getBeanName() {
        return beanName;
    }

    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    public String getQueryBeanName() {
        return queryBeanName;
    }

    public void setQueryBeanName(String queryBeanName) {
        this.queryBeanName = queryBeanName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public List<FieldInfo> getFieldList() {
        return fieldList;
    }

    public void setFieldList(List<FieldInfo> fieldList) {
        this.fieldList = fieldList;
    }

    public Map<String, List<FieldInfo>> getKeyIndexMap() {
        return keyIndexMap;
    }

    public void setKeyIndexMap(Map<String, List<FieldInfo>> keyIndexMap) {
        this.keyIndexMap = keyIndexMap;
    }

    public Boolean getHaveDate() {
        return haveDate;
    }

    public void setHaveDate(Boolean haveDate) {
        this.haveDate = haveDate;
    }

    public Boolean getHaveDateTime() {
        return haveDateTime;
    }

    public void setHaveDateTime(Boolean haveDateTime) {
        this.haveDateTime = haveDateTime;
    }
}
