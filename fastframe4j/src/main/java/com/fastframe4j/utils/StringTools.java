package com.fastframe4j.utils;

import com.fastframe4j.bean.Constants;
import org.apache.commons.lang3.ArrayUtils;

public class StringTools {

    public static void main(String[] args) {
        System.out.println(toCamelCase("t"));
    }

    public static String toCamelCase(String field) {
        return toCamelCase(field, true);
    }

    public static String convert2JavaType(String type) {
        if (ArrayUtils.contains(Constants.SQL_INTEGER_TYPE, type)) {
            return "Integer";
        } else if (ArrayUtils.contains(Constants.SQL_LONG_TYPE, type)) {
            return "Long";
        } else if (ArrayUtils.contains(Constants.SQL_DECIMAL_TYPE, type)) {
            return "BigDecimal";
        } else if (ArrayUtils.contains(Constants.SQL_STRING_TYPE, type)) {
            return "String";
        } else if (ArrayUtils.contains(Constants.SQL_DATE_TYPE, type)) {
            return "Date";
        } else if (ArrayUtils.contains(Constants.SQL_DATE_TIME_TYPE, type)) {
            return "DateTime";
        } else if (ArrayUtils.contains(Constants.SQL_TIME_TYPE, type)) {
            return "Time";
        } else if (ArrayUtils.contains(Constants.SQL_BYTES_TYPE, type)) {
            return "bytes";
        } else {
            throw new RuntimeException("无法识别的类型" + type);
        }
    }

    public static String toCamelCase(String field, Boolean firstLetterUpperCase) {
        if (field.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        String[] words = field.split("_");
        sb.append(firstLetterUpperCase ? upperCaseFirstLetter(words[0]) : words[0]);
        for (int i = 1; i < words.length; i++) {
            sb.append(upperCaseFirstLetter(words[i]));
        }
        return sb.toString();
    }

    private static String upperCaseFirstLetter(String word) {
        if (word.isEmpty()) return word;
        return word.substring(0, 1).toUpperCase() + word.substring(1);
    }
}
