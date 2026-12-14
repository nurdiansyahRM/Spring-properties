package com.perdana.programmer.config.value;

import lombok.Getter;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.stereotype.Component;

@SpringBootTest(classes = ApplicationValueTest.TestApplication.class)
public class ApplicationValueTest {

    @Autowired
    private TestApplication.ApplicationProperties properties;

    @Autowired
    private TestApplication.SystemProperties systemProperties;
    @Test
    void testValueProperties() {
        Assertions.assertEquals("Belajar Spring Boot",properties.getName());
        Assertions.assertEquals(1,properties.getVersion());
        Assertions.assertEquals(false, properties.isProductionMode());
    }

    @Test
    void testValueSystemProperties() {
        Assertions.assertEquals("C:\\Program Files\\Java\\jdk-25.0.5.0.2", systemProperties.getJava_home());
    }
    @SpringBootApplication
    public static class TestApplication{
        @Component
        @Getter
        public static class SystemProperties{
            @Value("${JAVA_HOME}")
            private String java_home;
        }
        @Component
        @Getter
        public static class ApplicationProperties{
            @Value("${spring.application.name}")
            private String name;
            @Value("${spring.application.version}")
            private Integer version;
            @Value("${spring.application.produciton-mode}")
            private boolean productionMode;

        }
    }
}
