package sn.isi.dsbd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"sn.isi.dsbd", "sn.isi.greeting"})
public class DsbdHelloApplication {

    public static void main(String[] args) {
        SpringApplication.run(DsbdHelloApplication.class, args);
    }
}
