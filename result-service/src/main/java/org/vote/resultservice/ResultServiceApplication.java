package org.vote.resultservice;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.vote.resultservice.entities.VoteResult;

@SpringBootApplication
public class ResultServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ResultServiceApplication.class, args);
    }

    @Bean
    public CommandLineRunner initVoteResults() {
        return args -> {
            // Création de VoteResult avec Builder
            VoteResult result1 = VoteResult.builder()
                    .candidateName("Alice")
                    .totalVotes(120L)
                    .build();

            VoteResult result2 = VoteResult.builder()
                    .candidateName("Bob")
                    .totalVotes(95L)
                    .build();

            VoteResult result3 = VoteResult.builder()
                    .candidateName("Charlie")
                    .totalVotes(60L)
                    .build();

            // Affichage pour vérification
            System.out.println(result1);
            System.out.println(result2);
            System.out.println(result3);
        };
    }
}
