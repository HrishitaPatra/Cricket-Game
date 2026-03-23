package com.example.demo.controller;

import com.example.demo.dto.CreateMatchRequest;
import com.example.demo.service.CreateMatchService;
import com.example.demo.service.MatchService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/match")
public class MatchController {

    private final MatchService matchService;
    private final CreateMatchService createMatchService;

    public MatchController(MatchService matchService, CreateMatchService createMatchService) {
        this.matchService = matchService;
        this.createMatchService = createMatchService;
    }

    //first to create a match
    @PostMapping("/create")
    public String creatingMatch(@RequestBody CreateMatchRequest matchRequest){
        return createMatchService.createMatch(matchRequest);
    }

    @PostMapping("/play/{id}")
    public void playMatch(@PathVariable String id){
        if(!matchService.canPlay(id)){
            throw new RuntimeException("Match already ended");
        }
        else{
            matchService.playMatch(id);
            matchService.updateCareerStats();
        }


    }

    @GetMapping("{id}/scorecard")
    public String getScorecard(@PathVariable String id){
        return matchService.getScorecard(id);
    }
}
