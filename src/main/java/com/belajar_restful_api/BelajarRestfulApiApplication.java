package com.belajar_restful_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity(prePostEnabled = true)//Untuk Mengaktifkan Cek Role, kalau gak gak aktif fitur cek role untuk akses endpointnya
public class BelajarRestfulApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BelajarRestfulApiApplication.class, args);
	}

}
