package com.fastframe4j.utils;

import com.fastframe4j.constant.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;


public class PropertiesUtil {

    private static final Logger logger = LoggerFactory.getLogger(PropertiesUtil.class);
    private static final Properties props = new Properties();
    private static final Map<String, String> PROPS_MAP = new ConcurrentHashMap<>();

    /**
     * 在静态代码块中初始化属性的读取,存放到PROPS_MAP中
     */
    static {
        try (InputStream in = PropertiesUtil.class.getClassLoader().getResourceAsStream(Constants.PROP_PATH)) {
            props.load(in);

            for (Object o : props.keySet()) {
                String key = (String) o;
                PROPS_MAP.put(key, props.getProperty(key));
            }
        } catch (IOException e) {
            logger.error("配置文件读取失败", e);
        }
    }

    /**
     * 根据key获取对应属性
     *
     * @param key key
     * @return properties
     */
    public static String getProperties(String key) {
        return PROPS_MAP.get(key);
    }

//    public static void main(String[] args) {
//        System.out.println(getProperties("database.driver.name"));
//    }
}
