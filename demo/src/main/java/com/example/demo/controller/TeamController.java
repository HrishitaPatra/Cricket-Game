package com.example.demo.controller;

import com.example.demo.dto.CreateTeamRequest;
import com.example.demo.model.Team;
import com.example.demo.repository.TeamRepository;
import com.example.demo.service.CreateTeamService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

//create teams
@RequestMapping("/team")
public class TeamController {

    private TeamRepository teamRepository;
    private final CreateTeamService createTeamService;

    public TeamController(TeamRepository teamRepository, CreateTeamService createTeamService){
        this.teamRepository = teamRepository;
        this.createTeamService = createTeamService;
    }

    @PostMapping("/create")
    public void createTeams(@RequestBody Team team){
        teamRepository.save(team);
    }

    @GetMapping("/id")
    public void getTeam(@PathVariable String id){
        teamRepository.findById(id);
    }

    @GetMapping("/all")
    public List<Team> getAllTeams(){
        return teamRepository.findAll();
    }

    @PostMapping("/createWithPlayers")
    public String createWithPlayers(@RequestBody CreateTeamRequest teamRequest){
        return createTeamService.createTeamWithPlayers(teamRequest);

    }

}
