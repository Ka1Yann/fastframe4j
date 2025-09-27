package com.fastframe4j.bean;

import com.fastframe4j.utils.PropertiesUtil;

public class Constants {

    /**
     * properties path
     */
    public static final String PROP_PATH = "application.properties";

    /**
     * properties keys
     */
    public static final String DATABASE_DRIVER_NAME;
    public static final String DATABASE_URL;
    public static final String DATABASE_USERNAME;
    public static final String DATABASE_PASSWORD;
    public static final boolean TABLE_PREFIX_IGNORE;
    public static final String QUERY_BEAN_SUFFIX;

    /**
     * sql
     */
    public static final String SQL_SHOW_TABLE_STATUS = "SHOW TABLE STATUS";
    public static final String SQL_SHOW_FULL_FIELDS_FROM_table = "SHOW FULL FIELDS FROM ";
    public static final String SQL_SHOW_INDEX_FROM_table = "SHOW INDEX FROM ";

    /**
     * sql type
     */
    public static final String[] SQL_INTEGER_TYPE = new String[]{"int", "tinyint", "smallint", "mediumint", "integer", "year"};
    public static final String[] SQL_LONG_TYPE = new String[]{"bigint"};
    public static final String[] SQL_DECIMAL_TYPE = new String[]{"float", "double", "decimal"};
    public static final String[] SQL_STRING_TYPE = new String[]{"char", "varchar", "tinytext", "text", "mediumtext", "longtext", "enum", "set"};
    public static final String[] SQL_DATE_TYPE = new String[]{"date"};
    public static final String[] SQL_TIME_TYPE = new String[]{"time"};
    public static final String[] SQL_DATE_TIME_TYPE = new String[]{"datetime", "timestamp"};
    public static final String[] SQL_BYTES_TYPE = new String[]{"bit", "binary", "varbinary", "tinyblob", "blob", "mediumblob", "longblob"};

    /**
     * fields
     */
    public static final String FIELD_TABLE_NAME = "name";
    public static final String FIELD_TABLE_COMMENT = "comment";
    public static final String FIELD_FIELD = "field";
    public static final String FIELD_TYPE = "type";
    public static final String FIELD_EXTRA = "extra";
    public static final String FIELD_COMMENT = "comment";
    public static final String FIELD_KEY_NAME = "key_name";
    public static final String FIELD_NON_UNIQUE = "non_unique";
    public static final String FIELD_COLUMN_NAME = "column_name";


    static {
        DATABASE_DRIVER_NAME = PropertiesUtil.getProperties("database.driver.name");
        DATABASE_URL = PropertiesUtil.getProperties("database.url");
        DATABASE_USERNAME = PropertiesUtil.getProperties("database.username");
        DATABASE_PASSWORD = PropertiesUtil.getProperties("database.password");
        TABLE_PREFIX_IGNORE = Boolean.parseBoolean(PropertiesUtil.getProperties("table.prefix.ignore"));
        QUERY_BEAN_SUFFIX = PropertiesUtil.getProperties("query.bean.suffix");
    }

    /**
     * constants
     */
    public static final String KEY_AUTO_INCREMENT = "auto_increment";
}
