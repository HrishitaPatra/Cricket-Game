package org.example.controller;

//can optimise the play innings part so that its not called twice.

import org.example.entities.Innings;
import org.example.entities.Match;
import org.example.entities.Player;
import org.example.entities.Team;

import java.util.concurrent.ThreadLocalRandom;

public class MatchController {

    //starts by creating the teams
    //creates the number of overs

    //creation of teams: done
    //now overs will be there
    //make innings

    //make a match
    //keep updating runs for the match using the current innings
    //do for inning1 and then for inning2

    //flow is :
    //get the teams which are playing(which contains the players)
    //creat a match

    Team teamA;
    Team teamB;

    public Match match = new Match();

    public void setTeams(Team teamA, Team teamB) {
        this.teamA = teamA;
        this.teamB = teamB;
        match.setTeams(teamA, teamB);

        System.out.println("Teams created in controller and match");
    }

    public void setTeamName(String nameA, String nameB) {
        match.setTeamName(nameA, nameB);
        System.out.println("Team names set in match");
    }

    //inititalsiing it:
    //setting its overs and 2 innings:

    //setting overs of the match
    public void setOvers(int overs) {
        match.setOvers(overs);
        match.getInnings(1).setOvers(overs);
        match.getInnings(2).setOvers(overs);
        System.out.println("Overs set in match");
    }

    //creating 2 innings
    public void setInnings(Team teamA, Team teamB) {
        match.setInnings(teamA, teamB);
        System.out.println("Innings set in match");
    }


    //now starting actual match

    //first function to generate random runs -> fn1

    public int generateRandomRuns() {
        int runs = ThreadLocalRandom.current().nextInt(-1, 7); //-1 is for wicket
        return runs;
    }

    //starting first innings



    public void updatePlayerRuns(int runs, int inningNumber){

            //update the runs
            this.match.getInnings(inningNumber).teamBatting.getStriker().updateRuns(runs);
            this.match.getInnings(inningNumber).teamBatting.getStriker().updateBallsFaced();


            if(runs == 4){
                this.match.getInnings(inningNumber).teamBatting.getStriker().updateFours();
                System.out.println("Four!");
                this.match.getInnings(inningNumber).updateFours();
            }

            if(runs == 6){
                this.match.getInnings(inningNumber).updateSixes();
                System.out.println("Six!");
                this.match.getInnings(inningNumber).updateSixes();

            }

            //at the end after the runs have been updated for the striker
            if(runs % 2 != 0){
                this.match.getInnings(inningNumber).teamBatting.swapStriker();
            }

    }

    public void handleWicket(int inningNumber){
        if(match.getInnings(inningNumber).getWickets() == 10){
            System.out.println("All out!");
            System.out.println("Innings 1 has ended");
            System.out.println(" ");
            return;
        }

        //else go to next striker
        else{
            match.getInnings(inningNumber).teamBatting.setNextStriker();
        }



    }




    public void playInnings(int inningNumber) {
        //start by generating the runs
        //int runs = generateRandomRuns();

        //start overs
        //putting in a loop
        System.out.println("Starting innings" + inningNumber);

        int run = 0;
        for (int i = 0; i < match.overs; i++) {
            //create an over instance for each over
            for (int j = 0; j < 6; j++) {
                run = generateRandomRuns();
                if (run > -1) {

                    //updating the runs for the players
                    //if run is odd number : runs added to currentStriker
                    //then striker changes to the other player

                    updatePlayerRuns(run, inningNumber);
                    this.match.getInnings(inningNumber).updateRunsScored(run);
                    System.out.println("Runs scored in this ball: " + run);
                    System.out.println("Total runs scored as off now:" + this.match.getInnings(inningNumber).getRunsScored());

                    //now updating each over ball
                    this.match.getInnings(inningNumber).getOvers()[i].updateBall(run);
                    this.match.getInnings(inningNumber).updateBallsPlayed();


                } else {
                    //wicket
                    System.out.println("Wicket!");
                    this.match.getInnings(inningNumber).updateWickets();
                    this.match.getInnings(inningNumber).getOvers()[i].updateBall(run);
                    System.out.println("Total wickets taken till now " + match.getInnings(inningNumber).getWickets());

                    //method to handle wickets
                    handleWicket(inningNumber);

                }
            }
            System.out.println(" ");
            try {
                System.out.println("Showing last over");
                for (int k = 0; k < 6; k++) {
                    System.out.println(this.match.getInnings(inningNumber).getOvers()[i].balls[k] + " ");

                }

                System.out.println(" ");
                System.out.println("----------------------------------------------------------");


            } catch (Exception e) {

                throw new RuntimeException(e);

        }

        }


    }


    public void declareWinner(){
        if(this.match.getInnings(1).getRunsScored() > this.match.getInnings(2).getRunsScored()){
            System.out.println(this.match.getTeamA().getTeamName() + " wins!");
        }
        else{
            System.out.println(this.match.getTeamB().getTeamName() + " wins!");
        }
    }

    //to display the final team innings
    public void getInningsData(){
        //getting innings data and displaying it each player wise

        //innings1:
        //player wise
        declareWinner();
        System.out.println("Inning 1");
        System.out.println("Team: " + this.match.getTeamA().getTeamName());
        System.out.println("Runs scored: " + this.match.getInnings(1).getRunsScored());
        //Player[] players1 = this.match.getTeamA().getPlayers();
        for(int i = 0; i < 11; i++){
            System.out.println("Player: " + this.match.getTeamA().getPlayers()[i].getRuns());
        }

        System.out.println("-----------------------------------------------------------");

        //innings2:
        System.out.println("Inning 2");
        System.out.println("Team: " + this.match.getTeamB().getTeamName());
        System.out.println("Runs scored: " + this.match.getInnings(2).getRunsScored());
        for(int i = 0; i < 11; i++){
            System.out.println("Player: " + this.match.getTeamB().getPlayers()[i].getRuns());
        }

        System.out.println("-----------------------------------------------------------");

    }


}
