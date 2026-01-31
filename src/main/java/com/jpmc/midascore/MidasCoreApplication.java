package com.jpmc.midascore;

import com.jpmc.midascore.component.TransactionListener;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MidasCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(MidasCoreApplication.class, args);
//        TransactionListener transactionListener = new TransactionListener();
//        System.out.println(transactionListener.listen());
    }

}