package com.codingshuttle.piyanshu.week1.introduction.Introduction.To.SpringBoot;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    void pay(){
        System.out.println("Paying");
    }

    @PostConstruct
    public void afterInit(){
        System.out.println("Before Paying....");
    }

    @PreDestroy
    public void beforeDestroy(){
        System.out.println("After Payment is Done");
    }
}
