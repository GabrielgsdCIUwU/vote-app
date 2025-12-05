package edu.estatuas.appvotes.config;

import edu.estatuas.appvotes.model.OptionVote;
import edu.estatuas.appvotes.model.Vote;
import edu.estatuas.appvotes.repository.OptionVoteRepository;
import edu.estatuas.appvotes.repository.VoteRepository;
import edu.estatuas.appvotes.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInit implements CommandLineRunner {
    @Autowired
    private OptionVoteRepository repository;

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            repository.save(new OptionVote(
                    "Opción A", "Primera opción de votación", "https://gabrielgsd.developer.li/resources/img/Bonfire.avif"
            ));

            repository.save(new OptionVote(
                    "Opción B", "Segunda opción de votación", "https://gabrielgsd.developer.li/resources/img/KofiBanner.avif"
            ));

            repository.save(new OptionVote(
                    "Opción C", "Tercera opción de votación", "https://gabrielgsd.developer.li/resources/img/Azirax.avif"
            ));
        }

        try {
            userService.registerUser("test@test.com", "123456");
            userService.registerUser("usuario@ejemplo.com", "password");
            System.out.println("Testing users created:");
            System.out.println("- test@test.com / 123456");
            System.out.println("- usuario@ejemplo.com / password");
        } catch (Exception e) {
            System.out.println("Users already exist");
        }
    }
}
