package org.example.entities;

import org.example.enums.Role;

public class Player {

    //this is per player

    private Role role;
    private String playerName;
    private int runs = 0;
    private int ballsPlayed = 0;
    private int overs = 0;
    private int wickets = 0;
    private int fours = 0;
    private int sixes = 0;
    int ballsFaced = 0;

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

    public int getRuns(){
        return this.runs;
    }

    public void updateRuns(int runsScored){
        this.runs += runsScored;
    }


    public int getWickets(){
        return this.wickets;
    }

    //only for bowler
    public void updateWickets(){
        if(this.role == Role.bowler){
            this.wickets++;
        }
    }



    public void updateFours(){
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
    }
}
