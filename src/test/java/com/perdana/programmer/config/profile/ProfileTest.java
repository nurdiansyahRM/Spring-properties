package com.perdana.programmer.config.profile;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest(classes = ProfileTest.TestApplication.class)
@ActiveProfiles({"production"})
public class ProfileTest {

    @Autowired
    private TestApplication.SayHello sayHello;

    @Test
    void testProfile() {
        Assertions.assertEquals("Hello nurdin From production", sayHello.say("nurdin"));
    }

    @SpringBootApplication
    public static class TestApplication{

        public interface SayHello{
            String say(String name);
        }

        @Component
        @Profile({"local"})
        public static class LocalSayHello implements SayHello{
            @Override
            public String say(String name) {
                return "Hello " + name + " From local";
            }
        }

        @Component
        @Profile({"production"})
        public static class ProductionSayHello implements SayHello{
            @Override
            public String say(String name) {
                return "Hello " + name + " From production";
            }
        }
    }
}
