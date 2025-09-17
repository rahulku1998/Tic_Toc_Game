package org.example.lld_Tic_tac.GAME_design;

import java.util.Scanner;

public class Player {
    private final char symbol;
   public Player(char symbol){
       this.symbol=symbol;
   }

    public char getSymbol() {
        return symbol;
    }

    public Move play(){
       System.out.println("Fatching move from contrl");
       Scanner sc=new Scanner(System.in);
       int x=sc.nextInt();
       int y=sc.nextInt();
       return  new Move(x,y);
   }

}
