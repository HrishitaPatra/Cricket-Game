package com.example.demo.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
public class Team {
    //who all are the players
    //who is the current player
    @Id
    private String teamId;
    public String teamName;
    //Player[] players = new Player[11];
    String[] playerIds = new String[11];




}
