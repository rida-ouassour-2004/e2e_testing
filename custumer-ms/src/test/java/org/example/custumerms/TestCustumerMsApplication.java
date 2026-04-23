package org.example.custumerms;

import org.springframework.boot.SpringApplication;

public class TestCustumerMsApplication {

    public static void main(String[] args) {
        SpringApplication.from(CustumerMsApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
