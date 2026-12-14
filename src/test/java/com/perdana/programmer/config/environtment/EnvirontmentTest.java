package com.perdana.programmer.config.environtment;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;

@SpringBootTest(classes = EnvirontmentTest.ApplicationTest.class)
public class EnvirontmentTest {
    @Autowired
    private Environment environment;
        @Test
        void testEnvirontment() {
            String javaHome = environment.getProperty("JAVA_HOME");
            String mavenHome = environment.getProperty("MAVEN_HOME");
            Assertions.assertEquals("C:\\Program Files\\Java\\jdk-25.0.5.0.2", javaHome);
            Assertions.assertEquals("C:\\Program Files\\apache-maven-3.10.2", mavenHome);
        }


    @SpringBootApplication
    public static class ApplicationTest{
    }
}
