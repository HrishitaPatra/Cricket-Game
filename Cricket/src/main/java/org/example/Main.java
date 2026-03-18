package org.example;

import org.example.controller.MatchController;
import org.example.entities.Player;
import org.example.entities.Team;
import org.example.enums.Role;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

        System.out.println("CRICKET GAME");

        //1 : creating the teams with the players
        //2 : calling the match controller to start the match
        //3. ....

        System.out.println("Creating teams with players");
        Team teamA = new Team();
        for(int i = 0; i < 6; i++){
            teamA.getPlayers()[i] = new Player();
            teamA.getPlayers()[i].setStatus(Role.batsman);

        }

        for(int i = 6; i < 11; i++){
            teamA.getPlayers()[i] = new Player();
            teamA.getPlayers()[i].setStatus(Role.bowler);
        }

        Team teamB = new Team();
        for(int i = 0; i < 6; i++){
            teamB.getPlayers()[i] = new Player();
            teamB.getPlayers()[i].setStatus(Role.batsman);

        }

        for(int i = 6; i < 11; i++){
            teamB.getPlayers()[i] = new Player();
            teamB.getPlayers()[i].setStatus(Role.bowler);
        }

        //now after teams are built we need a match
        MatchController matchController = new MatchController();

        System.out.println("Starting the match");

        matchController.setTeams(teamA, teamB);
        matchController.setTeamName("Australia", "England");
        matchController.setOvers(5);
        matchController.setInnings(teamA, teamB);
        matchController.playInnings(1);
        matchController.playInnings(2);

        //at the end of the match displaying what happened in each inning
        /*System.out.println("Runs scored in inning1 " + matchController.match.getInnings1().getRunsScored());
        System.out.println("Runs scored in inning2 " + matchController.match.getInnings2().getRunsScored());*/

        matchController.getInningsData();


    }
}
