package net.temri.springbootprofiles;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")

public class DevDiagnostic {
    @Bean
    public CommandLineRunner run() {
        return args -> {
            System.out.println("Bonjour from dev.");
            // Add more diagnostic or setup code specific to the dev profile here
        };
    }
}
