package edu.estatuas.appvotes.controller;

import edu.estatuas.appvotes.model.Vote;
import edu.estatuas.appvotes.service.VoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/votacion")
@CrossOrigin(origins = "*")
public class VoteController {

    @Autowired
    private VoteService voteService;
    @GetMapping
    public ResponseEntity<List<Vote>> getOptions() {
        return ResponseEntity.ok(voteService.getAllOptions());
    }

    @PostMapping("/{id}/votar")
    public ResponseEntity<Vote> vote(@PathVariable Long id) {
        Vote vote = voteService.registerVote(id);
        return ResponseEntity.ok(vote);
    }

    @PostMapping
    public ResponseEntity<Vote> createOption(@RequestBody Vote vote) {
        return ResponseEntity.ok(voteService.createOption(vote));
    }
}
