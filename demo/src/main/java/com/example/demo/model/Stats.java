package com.example.demo.model;

import com.example.demo.enums.Role;
import lombok.Data;

@Data
public class Stats {
    private int runs = 0;
    private int ballsPlayed = 0;
    private int overs = 0;
    private int wickets = 0;
    private int fours = 0;
    private int sixes = 0;
    private int ballsFaced = 0;

    //players have already been made. so this is only for updating and non-repititon of logic


    public void updateRuns(int runsScored){
        this.runs += runsScored;
    }

    /*public int getWickets(){
        return this.wickets;
    }*/

    //only for bowler
    public void updateWickets(){
        this.wickets++;
    }

    public void updateFours(){
        this.fours++;
    }

    public void updateFoursBy(int fours){
        this.fours += fours;
    }

    public void updateSixes(){
        this.sixes++;
    }

    public void updateSixesBy(int sixes){
        this.sixes += sixes;
    }

    //this is for bowler
    public void updateBallsPlayed(){
        this.ballsPlayed++;
    }

    public void updateBallsPlayedBy(int ballsPlayed){
        this.ballsPlayed += ballsPlayed;
    }

    //this is for batsman
    public void updateBallsFaced(){
        this.ballsFaced++;
    }

    public void updateBallsFacedBy(int ballsFaced){
        this.ballsFaced += ballsFaced;
    }

    //this is only for bowler, invalid for batsman
    public void updateOvers(){
        this.overs++;
    }

    public void updateOversBy(int overs){
        this.overs += overs;
    }
}
