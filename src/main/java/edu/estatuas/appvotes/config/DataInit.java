package edu.estatuas.appvotes.config;

import edu.estatuas.appvotes.model.Vote;
import edu.estatuas.appvotes.repository.VoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInit implements CommandLineRunner {
    @Autowired
    private VoteRepository repository;

    @Override
    public void run(String... args) throws Exception {
        if (repository.count() == 0) {
            repository.save(new Vote(
                    "Opción A", "Primera opción de votación", "https://gabrielgsd.developer.li/resources/img/Bonfire.avif"
            ));

            repository.save(new Vote(
                    "Opción B", "Segunda opción de votación", "https://gabrielgsd.developer.li/resources/img/KofiBanner.avif"
            ));

            repository.save(new Vote(
                    "Opción C", "Tercera opción de votación", "https://gabrielgsd.developer.li/resources/img/Azirax.avif"
            ));
        }
    }
}
