package tests.junit5;

import lombok.SneakyThrows;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import utils.JsonHelper;

import java.io.FileInputStream;
import java.util.Properties;


public class PropertiesReaderTests {
    @Test
    @SneakyThrows
    @Tag("SMOKE")
    public void simpleReaderTests() {
        Properties properties = new Properties();
        FileInputStream fs = new FileInputStream("src/test/resources/project.properties");
        properties.load(fs);

        String url = properties.getProperty("url");
        boolean isProduction = Boolean.parseBoolean(properties.getProperty("is_production"));
        int threads = Integer.parseInt(properties.getProperty("threads"));

        System.out.println(url);
        System.out.println(isProduction);
        System.out.println(threads);
    }


    @Test
    @SneakyThrows
    @Tag("API")
    public void jacksonReaderTest(){
        Properties properties = new Properties();
        FileInputStream fs = new FileInputStream("src/test/resources/project.properties");
        properties.load(fs);

        String json = JsonHelper.toJson(properties);
    }
}
