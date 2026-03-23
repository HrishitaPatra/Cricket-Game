package com.example.demo.model;
import com.example.demo.enums.Role;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
//import lombok.Data;

@Document
@Data
public class Player {

    //this is per player
    @Id

    private String playerId;
    private Role role;
    private String playerName;


    private Stats stats = new Stats();

    //have to keep in mind bowler and batsman
    //to ensure only one among the three is used
    public void setStatus(Role roleGiven){
        this.role = roleGiven;
    }

    public void setName(String name){
        this.playerName = name;
    }

    public String getName(){
        return this.playerName;
    }

    /*public void updateRuns(int runsScored){
        this.runs += runsScored;
    }*/


    /*public int getWickets(){
        return this.wickets;
    }*/

    //only for bowler
    /*public void updateWickets(){
        if(this.role == Role.bowler){
            this.wickets++;
        }
    }*/



    /*public void updateFours(){
        this.fours++;
    }

    public void updateSixes(){
        this.sixes++;
    }

    //this is for bowler
    public void updateBallsPlayed(){
        this.ballsPlayed++;
    }

    //this is for batsman
    public void updateBallsFaced(){
        this.ballsFaced++;
    }

    //this is only for bowler, invalid for batsman
    public void updateOvers(){
        this.overs++;
    }*/


}
