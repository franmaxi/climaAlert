package ar.edu.utn.frba.dds.tarea_dds;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TareaDdsApplication {

    public static void main(String[] args) {
        SpringApplication.run(TareaDdsApplication.class, args);
    }
}
