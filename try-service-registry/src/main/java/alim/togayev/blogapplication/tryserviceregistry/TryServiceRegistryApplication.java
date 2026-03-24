package alim.togayev.blogapplication.tryserviceregistry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class TryServiceRegistryApplication {

    public static void main(String[] args) {
        SpringApplication.run(TryServiceRegistryApplication.class, args);
    }

}
