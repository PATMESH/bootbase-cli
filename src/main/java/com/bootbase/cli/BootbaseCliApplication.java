package com.bootbase.cli;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.Banner;

@SpringBootApplication
public class BootbaseCliApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(BootbaseCliApplication.class);
        app.setBannerMode(Banner.Mode.OFF);
        System.exit(SpringApplication.exit(app.run(args)));
    }
}