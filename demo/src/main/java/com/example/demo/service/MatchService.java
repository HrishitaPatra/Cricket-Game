package com.example.demo.service;

//can optimise the play innings part so that its not called twice.

import com.example.demo.enums.Role;
import com.example.demo.model.*;
import com.example.demo.repository.MatchRepository;
import com.example.demo.repository.PlayerRepository;
import com.example.demo.enums.matchStatus;
import org.springframework.stereotype.Service;


import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

@Service
public class MatchService {
    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;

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

    public Match match;

    public MatchService(MatchRepository matchRepository, PlayerRepository playerRepository) {
        this.matchRepository = matchRepository;
        this.playerRepository = playerRepository;
    }

    public void initMatch(){
        this.match = new Match();
    }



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

        //after defining all that:

    }







    //now starting actual match

    //first function to generate random runs -> fn1

    public int generateRandomRuns(int inningNumber) {
        int random = ThreadLocalRandom.current().nextInt(0, 100);
        if(match.getInnings(inningNumber).getStriker().getRole() == Role.batsman){
            if(random < 5){
                return -1;
            }
        }
        else{
            if(random < 20){
                return -1;
            }
        }
        return ThreadLocalRandom.current().nextInt(0, 7); //-1 is for wicket

    }

    public boolean canPlay(String id){
        return matchRepository.findById(id).orElseThrow().getStatus() != matchStatus.ended;
    }

    //starting first innings



    public void updatePlayerRuns(int runs, int inningNumber){

            //update the runs
            //updating per player runs :
            this.match.getInnings(inningNumber).getStriker().getStats().updateRuns(runs);
            //at the end can update overall runs to the player in career
            //this.match.getInnings(inningNumber).teamBatting.getStriker().getStats().updateRuns(runs);
            this.match.getInnings(inningNumber).getStriker().getStats().updateBallsFaced();


            if(runs == 4){
                this.match.getInnings(inningNumber).getStriker().getStats().updateFours();
                System.out.println("Four!");
                this.match.getInnings(inningNumber).updateFours();
            }

            if(runs == 6){
                this.match.getInnings(inningNumber).getStriker().getStats().updateSixes();

                System.out.println("Six!");
                this.match.getInnings(inningNumber).updateSixes();

            }

            //at the end after the runs have been updated for the striker
            if(runs % 2 != 0){
                this.match.getInnings(inningNumber).swapStriker();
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
            match.getInnings(inningNumber).setNextStriker();
        }

    }

    public void initInningsPlayers(int inningNumber){
        //first fetch all the ids of the players in that team
        //etract all those players matching that id by using findbyid
        //then use stream and make them playerinmatch

        List<Player> playersFromDb =
                playerRepository.findByIds(
                        Arrays.asList(match.getInnings(inningNumber)
                                .getTeamBatting()
                                .getPlayerIds())
                );

        /*String[] playerIdStrings = match.getInnings(inningNumber).getTeamBatting().getPlayerIds();
        List<Player> playersFromDb = new ArrayList<>();
        for (String playerId : playerIdStrings) {
            playerRepository.findById(playerId).ifPresent(playersFromDb::add);
        }*/

        //for debugging
        System.out.println("Player IDs from team: " + Arrays.toString(match.getInnings(inningNumber).getTeamBatting().getPlayerIds()));
        System.out.println("Players fetched from DB: " + playersFromDb.size());
        playersFromDb.forEach(p -> System.out.println("  - " + p.getPlayerName()));


        //List<Player> playersFromDb = playerRepository.findAllById(List.of(match.getInnings(inningNumber).getTeamBatting().getPlayerIds()));
        List<PlayerInMatch> players = playersFromDb.stream()
                .map(player -> {
                    PlayerInMatch pim = new PlayerInMatch();
                    pim.setPlayerId(player.getPlayerId());
                    pim.setPlayerName(player.getPlayerName());
                    pim.setStats(new Stats());
                    pim.setRole(player.getRole());
                    return pim;
                })
                .collect(Collectors.toList());

        match.getInnings(inningNumber).setPlayers(players);
    }


    public void playInnings(int inningNumber) {
        //start by generating the runs
        //int runs = generateRandomRuns();

        //start overs
        //putting in a loop
        System.out.println("Starting innings" + inningNumber);
        boolean allOut = false;


        //initialising players of the innings(majorly batsman

        initInningsPlayers(inningNumber);

        int run = 0;
        for (int i = 0; i < match.overs && !allOut && match.getStatus() == matchStatus.inProgress; i++) {
            //create an over instance for each over
            this.match.getInnings(inningNumber).getOvers()[i] = new Overs();
            for (int j = 0; j < 6; j++) {

                run = generateRandomRuns(inningNumber);
                if (run > -1) {

                    //updating the runs for the players
                    //if run is odd number : runs added to currentStriker
                    //then striker changes to the other player

                    updatePlayerRuns(run, inningNumber);
                    this.match.getInnings(inningNumber).updateRunsScored(run);
                    System.out.println("Runs scored in this ball: " + run);
                    System.out.println("Total runs scored as off now:" + this.match.getInnings(inningNumber).getRunsScored());

                    if(inningNumber == 2 && this.match.getInnings(inningNumber).getRunsScored() > this.match.getInnings(1).getRunsScored()){
                        match.setStatus(matchStatus.ended);
                        break;
                    }
                    //now updating each over ball
                    this.match.getInnings(inningNumber).getOvers()[i].updateBall(run);
                    this.match.getInnings(inningNumber).updateBallsPlayed();


                } else {
                    //wicket
                    System.out.println("Wicket!");
                    if(match.getInnings(inningNumber).getWickets() < 10){
                        this.match.getInnings(inningNumber).updateWickets();
                        this.match.getInnings(inningNumber).getOvers()[i].updateBall(run);
                        System.out.println("Total wickets taken till now " + match.getInnings(inningNumber).getWickets());

                        //method to handle wickets
                        handleWicket(inningNumber);
                        this.match.getInnings(inningNumber).updateBallsPlayed();
                        if(match.getInnings(inningNumber).getWickets() == 10){
                            allOut = true;
                            break;
                        }
                    }



                }
            }

            this.match.getInnings(inningNumber).swapStriker();

            System.out.println(" ");
            try {
                System.out.println("Showing last over");
                for (int k = 0; k < 6; k++) {
                    System.out.println(this.match.getInnings(inningNumber).getOvers()[i].balls[k] + " ");

                }

                matchRepository.save(match);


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
            this.match.setWinner(match.getTeamA().getTeamName());
        }
        else{
            System.out.println(this.match.getTeamB().getTeamName() + " wins!");
            this.match.setWinner(match.getTeamB().getTeamName());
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
            System.out.println("Player: " + this.match.getInnings(1).getPlayers().get(i).getPlayerName() + " " + this.match.getInnings(1).getPlayers().get(i).getStats().getRuns());
        }

        System.out.println("-----------------------------------------------------------");

        //innings2:
        System.out.println("Inning 2");
        System.out.println("Team: " + this.match.getTeamB().getTeamName());
        System.out.println("Runs scored: " + this.match.getInnings(2).getRunsScored());
        for(int i = 0; i < 11; i++){
            System.out.println("Player: " + this.match.getInnings(2).getPlayers().get(i).getPlayerName() + " " +  this.match.getInnings(2).getPlayers().get(i).getStats().getRuns());
        }

        System.out.println("-----------------------------------------------------------");

    }

    public String getWinner(String id){
        Match match = matchRepository.findById(id).orElseThrow();

        if(match.getInnings(1).getRunsScored() > match.getInnings(2).getRunsScored()){
            return match.getTeamA().getTeamName();
        }
        else{
            return match.getTeamB().getTeamName();
        }
    }



    public void completeMatch(){
        matchRepository.save(match);
    }

    public void makeScoreCard(StringBuilder sb, Innings innings){

        //first the team runs and run rate
        sb.append("Team: ").append(innings.getTeamBatting().getTeamName())
                .append(" - ")
                .append(innings.getRunsScored())
                .append("/")
                .append(innings.getWickets())
                .append(" (")
                .append(innings.getBallsPlayed() / 6)
                .append(".")
                .append(innings.getBallsPlayed() % 6)
                .append(")")
                .append("\n\n");

        //now printing the table
        sb.append(String.format("%-20s %-5s %-5s %-5s %-5s\n",
                "Batsman", "R", "B", "4s", "6s"));

        sb.append("----------------------------------------------------\n");

        //for displaying players and thier scores
        for(PlayerInMatch player : innings.getPlayers()){
            sb.append(String.format("%-20s %-5d %-5d %-5d %-5d\n",
                    player.getPlayerName(),
                    player.getStats().getRuns(),
                    player.getStats().getBallsFaced(),
                    player.getStats().getFours(),
                    player.getStats().getSixes()));
        }



        //displaying run rate
        sb.append("Run Rate: ")
                .append(String.format("%.2f", (float)innings.getRunsScored() / (innings.getBallsPlayed() / 6)))
                .append("\n");

        //now printing the overs
        int oversPlayed = innings.getBallsPlayed() / 6;
        for(int i = 0; i < oversPlayed && i < innings.getOvers().length; i++){
            sb.append("Over ").append(i + 1).append(": ");
            for(int j = 0; j < 6; j++){
                sb.append(innings.getOvers()[i].getBalls()[j]).append(" ");
            }
            sb.append("\n");
        }

    }

    public String getScorecard(String id){
        Match match = matchRepository.findById(id).orElseThrow();
        StringBuilder sb = new StringBuilder();

        sb.append("\n============================SCORECARD=================================\n");
        makeScoreCard(sb, match.getInnings1());
        sb.append("\n----------------------------------------------------------------------\n\n");

        //now for innings2:
        makeScoreCard(sb, match.getInnings2());

        //declaring winner
        sb.append("\n Winner: ").append(getWinner(id)).append(" :)");
        sb.append("\n============================END=================================\n");

        return sb.toString();

    }

    public Match saveMatch(){
        matchRepository.save(this.match);
        return this.match;
    }

    public void playMatch(String id){
        this.match = matchRepository.findById(id).orElseThrow();
        playInnings(1);
        playInnings(2);
        declareWinner();
        getInningsData();
        completeMatch();
    }

    public void updateFromInnings(Innings innings) {
        for (PlayerInMatch pim : innings.getPlayers()) {

            Player player = playerRepository
                    .findById(pim.getPlayerId())
                    .orElseThrow();

            player.getStats().updateRuns(pim.getStats().getRuns());
            player.getStats().updateBallsPlayedBy(pim.getStats().getBallsPlayed());
            player.getStats().updateBallsFacedBy(pim.getStats().getBallsFaced());
            player.getStats().updateFoursBy(pim.getStats().getFours());
            player.getStats().updateSixesBy(pim.getStats().getSixes());

            //now saving the player to the player repository
            playerRepository.save(player);
        }
    }

    public void updateCareerStats(){
        updateFromInnings(match.getInnings1());
        updateFromInnings(match.getInnings2());

    }


}
