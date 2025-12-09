package org.eddytucubal.dex_auth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@EnableDiscoveryClient
@EnableFeignClients
@SpringBootApplication
public class DexAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(DexAuthApplication.class, args);
	}

    @Autowired
    PasswordEncoder encoder;

    @Bean
    public CommandLineRunner testEncoder() {
        return args -> {
            String original = "1234";
            String encoded = encoder.encode(original);

            System.out.println("Original: " + original);
            System.out.println("Encoded: " + encoded);
            System.out.println("Match: " + encoder.matches(original, encoded));
        };
    }
}
