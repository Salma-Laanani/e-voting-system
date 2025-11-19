package org.vote.voteservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.vote.voteservice.entities.Vote;

import java.time.LocalDateTime;

@SpringBootApplication
public class VoteServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(VoteServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner initVotes() {
        return args -> {
            // Création de votes avec Builder
            Vote vote1 = Vote.builder()
                    .voterId(1001L)
                    .candidateName("Alice")
                    .voteTime(LocalDateTime.now())
                    .build();

            Vote vote2 = Vote.builder()
                    .voterId(1002L)
                    .candidateName("Bob")
                    .voteTime(LocalDateTime.now())
                    .build();

            Vote vote3 = Vote.builder()
                    .voterId(1003L)
                    .candidateName("Charlie")
                    .voteTime(LocalDateTime.now())
                    .build();

            // Affichage des votes pour vérification
            System.out.println(vote1);
            System.out.println(vote2);
            System.out.println(vote3);
        };
    }
}
