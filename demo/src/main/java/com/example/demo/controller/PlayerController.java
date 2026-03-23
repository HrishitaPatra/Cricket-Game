package com.example.demo.controller;

import com.example.demo.model.Player;
import com.example.demo.repository.PlayerRepository;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/players")
public class PlayerController {

    private PlayerRepository playerRepository;

    public PlayerController(PlayerRepository playerRepository){
        this.playerRepository = playerRepository;
    }

    @PostMapping("/create")
    public String createPlayer(@RequestBody Player player){
        playerRepository.save(player);
        return "Player created";
    }

    @PostMapping("/createMany")
    public List<Player> createPlayers(@RequestBody List<Player> players) {
        return playerRepository.saveAll(players);
    }

    @GetMapping("/get/{id}")
    public Player getPlayer(@PathVariable String id){
        return playerRepository.findById(id).get();
    }

}
