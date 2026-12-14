package com.perdana.programmer.config.messagesource;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.support.ResourceBundleMessageSource;

import java.util.Locale;

public class MessageSourceTest {
    private ApplicationContext applicationContext;
    private MessageSource messageSource;

    @BeforeEach
    void setUp(){
        applicationContext = new AnnotationConfigApplicationContext(TestApplication.class);
        messageSource = applicationContext.getBean(MessageSource.class);
    }
    @Test
    void testDefaultLocale(){
        String message = messageSource.getMessage("hello", new Object[]{"nurdin"}, Locale.ENGLISH);
        Assertions.assertEquals("Hello nurdin", message);
    }
    @Test
    void testIndonesianLocale(){
        String message = messageSource.getMessage("hello", new Object[]{"nurdin"}, new Locale("in_ID"));
        Assertions.assertEquals("Halo nurdin", message);
    }
    @SpringBootTest
    public static class TestApplication {
        @Bean
        public MessageSource messageSource(){
            ResourceBundleMessageSource messageSource = new ResourceBundleMessageSource();
            messageSource.setBasenames("my");
            return messageSource;
        }
    }
}
