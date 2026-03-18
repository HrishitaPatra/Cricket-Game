package org.example.entities;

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
    private Match match;

    private Overs[] overs;

    /*public Innings(Match match) {
        this.match = match;
    }*/

    public void setTeams(Team bowling, Team batting){
        this.teamBowling = bowling;
        this.teamBatting = batting;

    }



    //initialising overs
    public void setOvers(int over){

        overs = new Overs[over];
        for(int i = 0; i < over; i++){
            overs[i] = new Overs();
        }
    }

    public Overs[] getOvers(){
        return overs;
    }


    //this will create an array of how many ever overs the user wants

    /*(public void startOvers(Overs overStart){
        this.over = overStart;
    }*/

    public int getRunsScored(){
        return this.runsScored;
    }

    public void updateRunsScored(int runs){
        //here this updates
        runsScored += runs;
    }

    public int getWickets(){
        return this.wickets;
    }

    public void updateWickets(){
        this.wickets += 1;
    }

    public int getFours(){
        return this.fours;
    }

    public void updateFours(){
        this.fours += 1;
    }

    public int getSixes(){
      return this.sixes;
    }

    public void updateSixes(){
        this.sixes += 1;
    }

    public int getBallsPlayed(){
        return this.ballsPlayed;
    }

    public void updateBallsPlayed(){
        this.ballsPlayed += 1;
    }

    //overs shud be in an innings
    //so each time we hv an innings, overs get created.

    //now updating the runs for the striker and non-striker:
    //after this we'll update everything



}
