package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.TournamentParticipantRepository;
import com.example.demo.repository.TournamentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TournamentServiceImpl implements TournamentService {

    private final TournamentRepository tournamentRepository;
    private final TournamentParticipantRepository participantRepository;

    public TournamentServiceImpl(TournamentRepository tournamentRepository, TournamentParticipantRepository participantRepository) {
        this.tournamentRepository = tournamentRepository;
        this.participantRepository = participantRepository;
    }

    @Override
    public Tournament createTournament(Tournament tournament, Cafe cafe) {
        tournament.setCafe(cafe);
        return tournamentRepository.save(tournament);
    }

    @Override
    public Optional<Tournament> getTournamentById(Long id) {
        return tournamentRepository.findById(id);
    }

    @Override
    public List<Tournament> getAllTournaments() {
        return tournamentRepository.findAll();
    }

    @Override
    public List<Tournament> getTournamentsByCafe(Cafe cafe) {
        return tournamentRepository.findAll().stream()
                .filter(t -> t.getCafe().getId().equals(cafe.getId()))
                .collect(Collectors.toList());
    }

    @Override
    public void joinTournament(Tournament tournament, User user) {
        // Check if user has already joined
        boolean hasJoined = tournament.getParticipants().stream()
                .anyMatch(p -> p.getUser().getId().equals(user.getId()));

        if (!hasJoined) {
            TournamentParticipant participant = new TournamentParticipant();
            participant.setTournament(tournament);
            participant.setUser(user);
            participantRepository.save(participant);
        }
    }
}
