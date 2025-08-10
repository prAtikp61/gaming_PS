package com.example.demo.controller;

import com.example.demo.model.Cafe;
import com.example.demo.model.Tournament;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.CafeService;
import com.example.demo.service.TournamentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tournaments")
public class TournamentController {

    private final TournamentService tournamentService;
    private final CafeService cafeService;
    private final UserRepository userRepository;

    public TournamentController(TournamentService tournamentService, CafeService cafeService, UserRepository userRepository) {
        this.tournamentService = tournamentService;
        this.cafeService = cafeService;
        this.userRepository = userRepository;
    }

    @GetMapping
    public String listTournaments(Model model) {
        model.addAttribute("tournaments", tournamentService.getAllTournaments());
        return "tournaments/list";
    }

    @GetMapping("/{id}")
    public String tournamentDetails(@PathVariable("id") Long id, Model model) {
        model.addAttribute("tournament", tournamentService.getTournamentById(id).orElseThrow());
        return "tournaments/details";
    }

    @GetMapping("/join/{id}")
    public String joinTournament(@PathVariable("id") Long id, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        Tournament tournament = tournamentService.getTournamentById(id).orElseThrow();
        tournamentService.joinTournament(tournament, user);
        return "redirect:/tournaments/" + id;
    }

    // Owner-specific methods
    @GetMapping("/new/{cafeId}")
    public String newTournamentForm(@PathVariable("cafeId") Long cafeId, Model model) {
        model.addAttribute("tournament", new Tournament());
        model.addAttribute("cafeId", cafeId);
        return "owner/tournament-form";
    }

    @PostMapping("/new/{cafeId}")
    public String createTournament(@PathVariable("cafeId") Long cafeId, @ModelAttribute("tournament") Tournament tournament) {
        Cafe cafe = cafeService.getCafeById(cafeId).orElseThrow();
        tournamentService.createTournament(tournament, cafe);
        return "redirect:/owner/cafes/" + cafeId;
    }
}
