package com.example.demo.service;

import com.example.demo.dto.CreateTeamRequest;
import com.example.demo.model.Player;
import com.example.demo.model.Team;
import com.example.demo.repository.PlayerRepository;
import com.example.demo.repository.TeamRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CreateTeamService {

    private final PlayerRepository playerRepository;
    private final TeamRepository teamRepository;

    public CreateTeamService(PlayerRepository playerRepository, TeamRepository teamRepository) {
        this.playerRepository = playerRepository;
        this.teamRepository = teamRepository;
    }

    public String createTeamWithPlayers(CreateTeamRequest teamRequest){

        //first save the players
        List<Player> savedPlayers = playerRepository.saveAll(teamRequest.getPlayers());
        System.out.println("Players saved");
        //now saving players and team name to team
        String[] playerIds = savedPlayers.stream()
                .map(Player::getPlayerId)
                .toArray(String[]::new);

        Team team = new Team();
        team.setTeamName(teamRequest.getTeamName());
        team.setPlayerIds(playerIds);

        return teamRepository.save(team).getTeamId();

    }


}
