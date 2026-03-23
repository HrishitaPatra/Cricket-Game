package com.example.demo.model;

import com.example.demo.enums.Role;
import lombok.Data;

@Data
public class PlayerInMatch {
    private String playerId;
    private Role role;
    private String playerName;

    private Stats stats = new Stats();

}
