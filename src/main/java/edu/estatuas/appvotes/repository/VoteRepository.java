package edu.estatuas.appvotes.repository;

import edu.estatuas.appvotes.model.Vote;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    boolean existsByEmail(String email);
}
