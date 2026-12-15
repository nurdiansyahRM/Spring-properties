package com.perdana.programmer.config.configurationproperties;

import com.perdana.programmer.config.ApplicationProperties;
import com.perdana.programmer.config.converter.StringToDataConverter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.convert.ApplicationConversionService;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Import;
import org.springframework.core.convert.ConversionService;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Arrays;
import java.util.Date;

@SpringBootTest(classes = ConfigurationPropertiesTest.TestApplication.class)
public class ConfigurationPropertiesTest {

    @Autowired
    private ApplicationProperties applicationProperties;
    @Autowired
    private ConversionService conversionService;

    @Test
    void testConfigurationProperties() {
        Assertions.assertEquals("Belajar Spring Boot", applicationProperties.getName());
        Assertions.assertEquals(1, applicationProperties.getVersion());
        Assertions.assertEquals(false, applicationProperties.isProdcutionMode());
    }
    @Test
    void testDatabaseProperties(){
        Assertions.assertEquals("nurdin", applicationProperties.getDatabase().getUsername());
        Assertions.assertEquals("123", applicationProperties.getDatabase().getPassword());
        Assertions.assertEquals("perdana", applicationProperties.getDatabase().getDatabase());
        Assertions.assertEquals("jdbc:postgresql://host:5432/perdana", applicationProperties.getDatabase().getUrl());
    }
    @Test
    void testCollectionProperties() {
        Assertions.assertEquals(Arrays.asList("products", "customers", "categories"), applicationProperties.getDatabase().getWhitelistTables());
        Assertions.assertEquals(100, applicationProperties.getDatabase().getMaxTablesSize().get("products"));
        Assertions.assertEquals(100, applicationProperties.getDatabase().getMaxTablesSize().get("customers"));
        Assertions.assertEquals(100, applicationProperties.getDatabase().getMaxTablesSize().get("categories"));
    }

    @Test
    void testEmbeddedProperties(){
        Assertions.assertEquals("default", applicationProperties.getDefaultRoles().get(0).getId());
        Assertions.assertEquals("Default Role", applicationProperties.getDefaultRoles().get(0).getName());
        Assertions.assertEquals("guest", applicationProperties.getDefaultRoles().get(1).getId());
        Assertions.assertEquals("Guest Role", applicationProperties.getDefaultRoles().get(1).getName());
    }

    @Test
    void testMapOfObjects() {
        Assertions.assertEquals("admin", applicationProperties.getRoles().get("admin").getId());
        Assertions.assertEquals("Admin Role", applicationProperties.getRoles().get("admin").getName());
        Assertions.assertEquals("finance", applicationProperties.getRoles().get("finance").getId());
        Assertions.assertEquals("Finance Role", applicationProperties.getRoles().get("finance").getName());
    }
    @Test
    void testDurationProperties(){
        Assertions.assertEquals(Duration.ofSeconds(10), applicationProperties.getDefaultTimeout());
    }

    @Test
    void testCustomConverter() {
        Date expireDate = applicationProperties.getExpireDate();
        var dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Assertions.assertEquals("2026-12-14", dateFormat.format(expireDate));
    }

    @Test
    void testConversionService() {
        Assertions.assertTrue(conversionService.canConvert(String.class, Date.class));
        Assertions.assertEquals(Duration.ofSeconds(10), conversionService.convert("10s", Duration.class));
    }

    @SpringBootApplication
    @EnableConfigurationProperties({
            ApplicationProperties.class
    })
    @Import(StringToDataConverter.class)
    public static class TestApplication{
        @Bean
        public ConversionService conversionService(StringToDataConverter stringToDataConverter){
            ApplicationConversionService conversionService = new ApplicationConversionService();
            conversionService.addConverter(stringToDataConverter);
            return conversionService;
        }
    }
}
