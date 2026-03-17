package base;

import io.restassured.RestAssured;
import java.io.FileInputStream;
import java.util.Properties;

public class BaseTest {

    public static String baseURL;

    static {
        try {
            Properties prop = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
            baseURL = prop.getProperty("baseURL");

            RestAssured.baseURI = baseURL;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}