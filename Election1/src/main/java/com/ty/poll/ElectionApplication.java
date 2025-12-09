package com.ty.poll;

import com.ty.poll.model.Candidate;
import com.ty.poll.model.User;
import com.ty.poll.repository.CandidateRepository;
import com.ty.poll.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;

@SpringBootApplication
public class ElectionApplication {

    public static void main(String[] args) {
        SpringApplication.run(ElectionApplication.class, args);
    }

    // Admin credentials (can be overridden in application.properties)
    @Value("${app.admin.username:admin}")
    private String adminUsername;

    @Value("${app.admin.password:admin123}")
    private String adminPassword;

    @Bean
    public CommandLineRunner initData(
            UserRepository userRepository,
            CandidateRepository candidateRepository,
            PasswordEncoder passwordEncoder // injected from SecurityConfig
    ) {
        return args -> {

            // ---- Create default admin if no user exists ----
            if (userRepository.count() == 0) {
                User admin = new User();
                admin.setUsername(adminUsername);
                admin.setPassword(passwordEncoder.encode(adminPassword));
                admin.setRole("ROLE_ADMIN");

                try {
                    admin.setVoted(false);
                } catch (NoSuchMethodError | NoClassDefFoundError | Exception ignored) {
                    // ignore if your User model doesn't have voted or setter
                }

                userRepository.save(admin);
                System.out.println("Default admin created: " + adminUsername);
            }

            // ---- Create sample candidates if empty ----
            if (candidateRepository.count() == 0) {

                Candidate c1 = new Candidate();
                c1.setName("Alice Johnson");
                c1.setParty("Party A");

                Candidate c2 = new Candidate();
                c2.setName("Bob Singh");
                c2.setParty("Party B");

                Candidate c3 = new Candidate();
                c3.setName("Carla Mendes");
                c3.setParty("Independent");

                candidateRepository.saveAll(Arrays.asList(c1, c2, c3));

                System.out.println("Seeded sample candidates.");
            }

        };
    }
}
