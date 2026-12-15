package com.perdana.programmer.config;

import com.perdana.programmer.config.converter.StringToDataConverter;
import com.perdana.programmer.config.runner.ApplicationPropertiesRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.convert.ApplicationConversionService;
import org.springframework.context.annotation.Bean;
import org.springframework.core.convert.ConversionService;

@SpringBootApplication
@EnableConfigurationProperties({
    ApplicationProperties.class
})
public class BelajarSpringConfigPropertiesApplication {
	@Bean
	public ConversionService conversionService(StringToDataConverter stringToDataConverter){
		ApplicationConversionService conversionService = new ApplicationConversionService();
		conversionService.addConverter(stringToDataConverter);
		return conversionService;
	}

	public static void main(String[] args) {
		SpringApplication.run(BelajarSpringConfigPropertiesApplication.class, args);
	}

}
