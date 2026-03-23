package com.example.demo.model;

import com.example.demo.enums.matchStatus;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
public class Match {
    //shud contain 2 innings
    //per inning more info
    //a match id
    @Id
    private String matchId;
    private Team teamA;
    private Team teamB;
    public int overs;
    private String winner;
    //creating 2 innings
    private Innings innings1 = new Innings();
    private Innings innings2 = new Innings();

    private matchStatus status = matchStatus.inProgress;
    /*public Match(){
        this.innings1 = new Innings(this);
        this.innings2 = new Innings(this);
    }*/

    /*public Team getTeamA(){
        return  teamA;
    }

    public Team getTeamB(){
        return teamB;
    }*/

    public void setTeams(Team teamA, Team teamB){
        this.teamA = teamA;
        this.teamB = teamB;
        System.out.println("Teams created");
    }

    //match has teams which has players
    //per team per match we need the players



    public void setTeamName(String nameA, String nameB){
        teamA.setTeamName(nameA);
        teamB.setTeamName(nameB);
        System.out.println("Team names set");
    }





    //deciding the overs
    public void setOvers(int over){
        this.overs = over;
        System.out.println("Overs set");
    }


    //initial to be decided by user, next innings is obviously the opposite
    public void setInnings(Team batting, Team bowling){
        innings1.setTeams(bowling, batting);
        innings2.setTeams(batting, bowling);
    }

    public Innings getInnings(int inningNumber){
        if(inningNumber == 1){
            return innings1;
        }
        else{
            return innings2;
        }
    }
    /*public Innings getInnings1(){
        return innings1;
    }

    public Innings getInnings2() {
        return innings2;
    }*/


}
