package org.example.entities;

public class Team {
    //who all are the players
    //who is the current player
    public String teamName;
    Player[] players = new Player[11];
    int currLastPlayer; //points to the currentPlayer
   //striker can be used in the match controller logic while deciding who's the one at strike
    int striker = 0;
    int nonStriker = 1;
    public Player[] getPlayers(){
        return players;
    }
    public Player getNextPlayer(){
        //if this is the last player
        if(currLastPlayer == 11){
            return null; // if null returned there means out or match ends
        }

        //if not last player, return the next player
        else{
            currLastPlayer += 1;
            return players[currLastPlayer];
        }

    }

    public void setTeamName(String name){
        this.teamName = name;
    }

    public String getTeamName(){
        return this.teamName;
    }

    public Player getStriker(){
        return players[striker];
    }

    public Player getNonStriker(){
        return players[nonStriker];
    }

    public void swapStriker(){
        int temp = striker;
        striker = nonStriker + 1;
        nonStriker = temp;

    }

    public void setNextStriker(){
        striker = currLastPlayer + 1;
        //non striker is still the same.
    }



}
