package org.example.soapspringboot.client;

import org.example.soapspringboot.calculator.AddResponse;
import org.example.soapspringboot.calculator.DivideResponse;
import org.example.soapspringboot.calculator.MultiplyResponse;
import org.example.soapspringboot.calculator.SubtractResponse;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@Configuration
public class ClientRunner {

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setPackagesToScan(
                "org.example.soapspringboot.calculator",
                "org.example.soapspringboot.temperature"
        );
        return marshaller;
    }

    @Bean
    public CalculatorClient calculatorClient(Jaxb2Marshaller marshaller) {
        CalculatorClient client = new CalculatorClient();
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }

    @Bean
    CommandLineRunner lookup(CalculatorClient client) {
        return args -> {
            try {
                AddResponse add = client.add(10, 5);
                System.out.println("Addition: 10 + 5 = " + add.getResult());

                SubtractResponse sub = client.subtract(10, 3);
                System.out.println("Soustraction: 10 - 3 = " + sub.getResult());

                MultiplyResponse mul = client.multiply(4, 7);
                System.out.println("Multiplication: 4 * 7 = " + mul.getResult());

                DivideResponse div = client.divide(20, 4);
                System.out.println("Division: 20 / 4 = " + div.getResult());

            } catch (Exception e) {
                System.out.println("Erreur client SOAP: " + e.getMessage());
            }
        };
    }
}