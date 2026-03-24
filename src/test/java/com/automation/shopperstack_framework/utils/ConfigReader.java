package com.automation.shopperstack_framework.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    static Properties prop;  //Properties is a Java class used to store data as key-value pairs.

    static {

        try {

            InputStream fis =ConfigReader.class.getClassLoader()
                             .getResourceAsStream("config.properties");

            
            /*src/main/resources
              src/test/resources  
             * these are automatically added in maven to the class path  and
               Java does NOT search your project folders directly.
                It searches the CLASSPATH.
             * 
             * 
             * Here we use this(ConfigReader.class.getClassLoader())
             *   Because Works only on local machine
             *   Fails in Jenkins ,Fails in CI/CD
            */
            
            
            if (fis == null) {
                throw new RuntimeException("config.properties file not found");
            }

            prop = new Properties();

            prop.load(fis);
            
            /*Properties stores data
              getProperty() retrieves data 
             * 
             * prop.load(fis); Read the file
               Store all keys and values into memory
             *  converts 
             * adminEmail=harishgowda@gmail.com  this to
             * Key   → adminEmail
               Value → harishgowda@gmail.com
               
               getProperty()  used to
               Take the key
               Find the value
               Return the value
               
             */
            

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
    public static String getProperty(String key) {

        return prop.getProperty(key);
    }
}