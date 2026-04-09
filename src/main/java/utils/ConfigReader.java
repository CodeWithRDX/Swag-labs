package utils;

import java.io.InputStream;
import java.util.Properties;
public class ConfigReader {
    private static Properties properties= new Properties();
    static {
        try{
            InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
            if(is==null){
                throw new RuntimeException("config.properties not found");
            }else{
                properties.load(is);
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    public static String getProperties(String Key) {
        return properties.getProperty(Key);
    }
}
