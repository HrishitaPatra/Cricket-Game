package com.example.demo.model;

import lombok.Data;

@Data
public class Overs {
    //keeps track of whats happening in each over
    //there will be an overs class per innings

    //innings:
    //in innings : per match : runs, batsmen scoring, bowler scoring, wickets, overs (what happened)

    //for overs : per innings there will be overs which will be passed as an argument.
    //have to keep track of what happened per ball here - runs or wicket
    //if runs how much
    //if wicket then w
    //if wicket then in over consider it as w
    //other runs go on from 0 to 6

    private int totalRuns = 0;
    private int totalWickets = 0;
    public String[] balls = new String[6];
    private int currBall = 0;

    //to update what happened in the ball

    public void updateBall(int update){

        if(currBall >= 6){
            return;
        }
        //validation will b in the function receiving the input
        if(update == -1){ //means its a wicket
            balls[currBall++] = "W";
            totalWickets++;
        }

        else{
            balls[currBall++] = Integer.toString(update);
            totalRuns += update;
        }

    }

    public int getCurrentBall(){
        return this.currBall;
    }
}
