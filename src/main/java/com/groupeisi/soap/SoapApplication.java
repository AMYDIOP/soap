package com.groupeisi.soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoapApplication {

        public static void main(String[] args) {
            SpringApplication.run(com.groupeisi.soap.SoapApplication.class, args);
            System.out.println("\n========================================");
            System.out.println("--> API SOAP demarree avec succes !");
            System.out.println("========================================");
            System.out.println("--> WSDL disponible a : http://localhost:8080/ws/banque.wsdl");
            System.out.println("--> Endpoint SOAP : http://localhost:8080/ws");
            System.out.println("========================================\n");
        }

}
