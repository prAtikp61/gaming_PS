package com.example.demo.service;

import com.example.demo.model.Cafe;
import com.example.demo.model.Tournament;
import com.example.demo.model.User;

import java.util.List;
import java.util.Optional;

public interface TournamentService {
    Tournament createTournament(Tournament tournament, Cafe cafe);
    Optional<Tournament> getTournamentById(Long id);
    List<Tournament> getAllTournaments();
    List<Tournament> getTournamentsByCafe(Cafe cafe);
    void joinTournament(Tournament tournament, User user);
}
