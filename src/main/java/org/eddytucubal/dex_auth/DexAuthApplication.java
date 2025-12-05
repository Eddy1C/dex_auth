package org.eddytucubal.dex_auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@EnableFeignClients
@SpringBootApplication
public class DexAuthApplication {

	public static void main(String[] args) {
		SpringApplication.run(DexAuthApplication.class, args);
	}

}
