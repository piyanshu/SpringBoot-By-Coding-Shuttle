package com.codingshuttle.piyanshu.week1.introduction.Introduction.To.SpringBoot;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    PaymentService paymentService(){
        return new PaymentService();
    }



}
