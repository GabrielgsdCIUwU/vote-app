package edu.estatuas.appvotes.controller;

import edu.estatuas.appvotes.model.Vote;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MainController {

    @GetMapping("/")
    public String list(Model model) {
        List<Vote> options = List.of(
            new Vote("Opción A", "Primera opción de votación", "https://gabrielgsd.developer.li/resources/img/Bonfire.avif"),
            new Vote("Opción B", "Segunda opción de votación", "https://gabrielgsd.developer.li/resources/img/KofiBanner.avif"),
            new Vote("Opción C", "Tercera opción de votación", "https://gabrielgsd.developer.li/resources/img/Azirax.avif")
        );
        model.addAttribute("votes", options);
        return "index";
    }
}
