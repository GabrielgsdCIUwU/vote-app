package edu.estatuas.appvotes.service;

import edu.estatuas.appvotes.model.OptionVote;
import edu.estatuas.appvotes.model.Vote;
import edu.estatuas.appvotes.repository.OptionVoteRepository;
import edu.estatuas.appvotes.repository.VoteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoteService {

    @Autowired
    private OptionVoteRepository repository;
    @Autowired
    private VoteRepository voteRepository;

    public List<OptionVote> getAllOptions() {
        return repository.findAll();
    }

    @Transactional
    public OptionVote registerVote(Long id, String email) {
        OptionVote voteOption = repository.findById(id).orElseThrow(() -> new RuntimeException("Vote option not found"));

        // Register vote
        Vote vote = new Vote(email, id);
        voteRepository.save(vote);

        // Increment vote count
        voteOption.incrementVotes();
        return repository.save(voteOption);
    }

    public boolean verifyIfUserVoted(String email) {
        return voteRepository.existsByEmail(email);
    }

    public OptionVote createOption(OptionVote voteOption) {
        return repository.save(voteOption);
    }
}
