package edu.estatuas.appvotes.service;

import edu.estatuas.appvotes.model.Vote;
import edu.estatuas.appvotes.repository.VoteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteService {

    @Autowired
    private VoteRepository repository;

    public List<Vote> getAllOptions() {
        return repository.findAll();
    }

    @Transactional
    public Vote registerVote(Long id) {
        Vote voteOption = repository.findById(id).get();

        voteOption.incrementVotes();
        return repository.save(voteOption);
    }

    public Vote createOption(Vote voteOption) {
        return repository.save(voteOption);
    }
}
