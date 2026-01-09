package com.tkxdpm_be;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class TkxdpmBEApplication {

    private static final Logger log = LoggerFactory.getLogger(TkxdpmBEApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(TkxdpmBEApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void logWhenReady() {
        String port = "8080"; // Mặc định cổng 8080
        String contextPath = "/tkxdpm/api/v1/"; // Mặc định không có context path
        log.info("✅ Server đã được bật thành công tại: http://localhost:{}{}", port, contextPath);
    }

}
