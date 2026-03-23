package com.example.demo.service;

import com.example.demo.dto.CreateMatchRequest;
import com.example.demo.model.Match;
import com.example.demo.model.Team;
import com.example.demo.repository.MatchRepository;
import com.example.demo.repository.TeamRepository;
import org.springframework.stereotype.Service;

@Service
public class CreateMatchService{

    private final MatchRepository matchRepository;
    private final MatchService matchService;
    private final TeamRepository teamRepository;

    public CreateMatchService(MatchRepository matchRepository, MatchService matchService, TeamRepository teamRepository) {
        this.matchRepository = matchRepository;
        this.matchService = matchService;
        this.teamRepository = teamRepository;
    }

    public String createMatch(CreateMatchRequest createMatchRequest){
        Team teamA = teamRepository.findById(createMatchRequest.getTeamAId()).orElseThrow();
        Team teamB = teamRepository.findById(createMatchRequest.getTeamBId()).orElseThrow();
        matchService.initMatch();
        matchService.setTeams(teamA, teamB);
        matchService.setOvers(createMatchRequest.getOvers());
        matchService.setInnings(teamA, teamB);
        Match savedMatch = matchService.saveMatch();
        return savedMatch.getMatchId();

    }



}


