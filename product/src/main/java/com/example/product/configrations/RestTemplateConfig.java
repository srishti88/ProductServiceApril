package com.example.product.configrations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {
    //create a bean of rest template

    //Note :name of the class and method does not make any diffrence
    @Bean
    public RestTemplate createRestTemplate(){
        return new RestTemplate();
    }


}
