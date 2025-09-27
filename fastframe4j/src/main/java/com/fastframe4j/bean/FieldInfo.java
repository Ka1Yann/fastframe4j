package com.fastframe4j.bean;

/**
 * 记录字段的信息, 建立 字段 与实体类bean的 属性 的对应关系
 */
public class FieldInfo {
    /**
     * 表中的字段名称
     */
    private String FieldName;

    /**
     * 实体类bean的属性名称
     */
    private String beanFieldName;

    /**
     * 字段在mysql中的类型
     */
    private String sqlType;

    /**
     * 字段对应的Java类型
     */
    private String javaType;

    /**
     * 字段备注
     */
    private String comment;

    /**
     * 字段是否是自增长
     */
    private Boolean isAutoIncrement;

    public String getFieldName() {
        return FieldName;
    }

    public void setFieldName(String fieldName) {
        FieldName = fieldName;
    }

    public String getBeanFieldName() {
        return beanFieldName;
    }

    public void setBeanFieldName(String beanFieldName) {
        this.beanFieldName = beanFieldName;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Boolean getAutoIncrement() {
        return isAutoIncrement;
    }

    public void setAutoIncrement(Boolean autoIncrement) {
        isAutoIncrement = autoIncrement;
    }

    public String getSqlType() {
        return sqlType;
    }

    public void setSqlType(String sqlType) {
        this.sqlType = sqlType;
    }

    public String getJavaType() {
        return javaType;
    }

    public void setJavaType(String javaType) {
        this.javaType = javaType;
    }
}
