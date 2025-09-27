package com.fastframe4j;

import com.alibaba.fastjson2.JSON;
import com.fastframe4j.bean.TableInfo;
import com.fastframe4j.builder.TableBuilder;

import java.util.List;

public class FastFrame4JApplication {
    public static void main(String[] args) {
        TableBuilder builder = new TableBuilder();
        List<TableInfo> tableInfos = builder.getTables();
        System.out.println("JSON.toJSONString(tableInfos) = " + JSON.toJSONString(tableInfos));
    }
}
