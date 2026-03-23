package com.example.demo.model;

import com.example.demo.repository.PlayerRepository;
import lombok.Data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Data
public class Innings {
    //for innings : info required :for total match:
    //-> which team batting, which team bowling, runs for the team, wickets, overs, players and their scoress
    //-> balls played till now, fours, sixes, run rate calculation(maybe)

    //innings basically contains all ingo : runs per ball, 4s, 6s, players runs too
    public Team teamBowling;
    public Team teamBatting;
    private int runsScored = 0;
    private int wickets = 0;
    private int fours = 0;
    private int sixes = 0;
    //need an array of 20 or 50 overs in an innings
    private int ballsPlayed;
    //private Overs over;
    //private Match match;

    private Overs[] overs;

    //private List<PlayerInMatch> players;
    int currLastPlayer = 1; //points to the currentLastPlayer
    int striker = 0; //striker can be used in the match controller logic while deciding who's the one at strike
    int nonStriker = 1;

    List<PlayerInMatch> players = new ArrayList<>();



    public void setTeams(Team bowling, Team batting){
        this.teamBowling = bowling;
        this.teamBatting = batting;



    }








    public PlayerInMatch getStriker(){
        return players.get(striker);
    }

    public PlayerInMatch getNonStriker(){
        return players.get(nonStriker);
    }

    public void swapStriker(){
        int temp = striker;
        striker = nonStriker;
        nonStriker = temp;

    }

    public void setNextStriker(){
        striker = currLastPlayer + 1;
        currLastPlayer += 1;
        //non striker is still the same.
    }




    public PlayerInMatch getNextPlayer(){
        //if this is the last player
        if(currLastPlayer == 11){
            return null; // if null returned there means out or match ends
        }

        //if not last player, return the next player
        else{
            currLastPlayer += 1;
            return players.get(currLastPlayer);
        }

    }



    //initialising overs
    public void setOvers(int over){

        overs = new Overs[over];
        for(int i = 0; i < over; i++){
            overs[i] = new Overs();
        }
    }


    //this will create an array of how many ever overs the user wants

    /*(public void startOvers(Overs overStart){
        this.over = overStart;
    }*/



    public void updateRunsScored(int runs){
        //here this updates
        runsScored += runs;
    }

    public void updateWickets(){
        this.wickets += 1;
    }

    /*public int getFours(){
        return this.fours;
    }*/

    public void updateFours(){
        this.fours += 1;
    }

    /*public int getSixes(){
      return this.sixes;
    }*/

    public void updateSixes(){
        this.sixes += 1;
    }

    /*public int getBallsPlayed(){
        return this.ballsPlayed;
    }*/

    public void updateBallsPlayed(){
        this.ballsPlayed += 1;
    }

    //overs shud be in an innings
    //so each time we hv an innings, overs get created.

    //now updating the runs for the striker and non-striker:
    //after this we'll update everything



}
