package edu.estatuas.appvotes.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OptionVoteRepository extends JpaRepository<edu.estatuas.appvotes.model.OptionVote, Long> {
}
