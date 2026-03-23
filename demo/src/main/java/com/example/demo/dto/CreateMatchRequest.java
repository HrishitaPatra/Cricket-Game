package com.example.demo.dto;

import com.example.demo.model.Team;
import lombok.Data;
import org.springframework.web.bind.annotation.RequestBody;

@Data
public class CreateMatchRequest{

    private String teamAId;
    private String teamBId;
    public int overs;


}
