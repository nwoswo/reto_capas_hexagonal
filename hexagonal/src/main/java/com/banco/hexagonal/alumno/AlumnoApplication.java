package com.banco.hexagonal.alumno;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@Slf4j
@SpringBootApplication
public class AlumnoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AlumnoApplication.class, args);
    }

}