package org.example.iotdemo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class IOTController {
    private static int counter = 0;
    private static final Logger log = LoggerFactory.getLogger(IOTController.class);

    @GetMapping("/")
    public String hello() {
        log.info("Received request {} for / endpoint", ++counter);
        return "Hola desde Raspberry Pi Zero 2 W";
    }

    @GetMapping("/status")
    public String status() {
        log.info("Received request for /status endpoint");
        return "Servidor activo: " + LocalDateTime.now();
    }
}
