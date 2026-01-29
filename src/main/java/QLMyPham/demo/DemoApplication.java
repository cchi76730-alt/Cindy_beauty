package QLMyPham.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("=========================================");
        System.out.println("🚀 Spring Boot Application Started");
        System.out.println("📡 Server: http://localhost:8080");
        System.out.println("🔗 CORS Enabled for React Native/Expo");
        System.out.println("=========================================");
    }
    
    // XÓA bean corsConfigurer() - dùng properties file thay thế
}