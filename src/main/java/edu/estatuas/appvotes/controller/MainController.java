package edu.estatuas.appvotes.controller;

import edu.estatuas.appvotes.model.OptionVote;
import edu.estatuas.appvotes.model.Vote;
import edu.estatuas.appvotes.service.VoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MainController {

    @Autowired
    private VoteService voteService;

    @GetMapping("/")
    public String list(Model model) {

        List<OptionVote> options = voteService.getAllOptions();

        model.addAttribute("votes", options);
        return "index";
    }

    @GetMapping("/login.html")
    public String login() {
        return "login";
    }

    @GetMapping("/register.html")
    public String register() {
        return "register";
    }
}
