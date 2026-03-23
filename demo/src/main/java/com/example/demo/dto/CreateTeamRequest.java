package com.example.demo.dto;

import com.example.demo.model.Player;
import lombok.Data;

import java.util.List;

@Data
public class CreateTeamRequest {

    private String teamName;
    private List<Player> players;

}
