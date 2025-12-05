package edu.estatuas.appvotes.controller;

import edu.estatuas.appvotes.dto.ErrorResponse;
import edu.estatuas.appvotes.model.OptionVote;
import edu.estatuas.appvotes.model.Vote;
import edu.estatuas.appvotes.service.UserService;
import edu.estatuas.appvotes.service.VoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/votacion")
@CrossOrigin(origins = "*")
public class VoteController {

    @Autowired
    private VoteService voteService;

    @Autowired
    private UserService userService;

    @GetMapping
    public ResponseEntity<List<OptionVote>> getOptions() {
        return ResponseEntity.ok(voteService.getAllOptions());
    }

    @PostMapping("/{id}/votar")
    public ResponseEntity<?> vote(@PathVariable Long id) {
        try {
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String email = auth.getName();

            if (userService.hasVoted(email)) {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(new ErrorResponse("User already voted"));
            }

            OptionVote option = voteService.registerVote(id, email);

            userService.setUserVoted(email);

            return ResponseEntity.ok(option);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ErrorResponse(e.getMessage()));
        }
    }

    @PostMapping
    public ResponseEntity<OptionVote> createOption(@RequestBody OptionVote optionVote) {
        return ResponseEntity.ok(voteService.createOption(optionVote));
    }
}
