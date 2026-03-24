package alim.togayev.blogapplication.trypostservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class TryPostServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(TryPostServiceApplication.class, args);
    }

}
