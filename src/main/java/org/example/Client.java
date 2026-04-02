package org.example;

import Controller.GameController;
import Model.*;
import Strategy.WinningStrategies.ColumnWinningStrategy;
import Strategy.WinningStrategies.DiagonalWinningStrategy;
import Strategy.WinningStrategies.RowWinningStrategy;
import Strategy.WinningStrategies.winningStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        GameController gameController = new GameController();
        Scanner sc=new Scanner(System.in);
        List<Player> players = new ArrayList<>();
        players.add(new HUMAN("Ayush", new Symbol('X'),PLAYERTYPE.HUMAN,1));
        players.add(new BOT("Cump",new Symbol('Y'),PLAYERTYPE.BOT,BOTDIFFICULTYLEVEL.EASY));
        List<winningStrategy> winningStrategies=new ArrayList<>();
        winningStrategies.add(new RowWinningStrategy());
        winningStrategies.add(new ColumnWinningStrategy());
        winningStrategies.add(new DiagonalWinningStrategy());
        // Initialize players
        Game game = gameController.startGame(3, players, winningStrategies);
//        while(gameController.getGameState(game).equals(GAMESTATE.IN_PROGRESS)){
//            gameController.DisplayBoard(game);
//            gameController.MakeMove(game);
//            gameController.DisplayBoard(game);
//            System.out.println("Do you want to Undo the move : [Y/N]");
//            String choice=sc.next();
//            if(choice.equals("Y")) {
//                gameController.undo(game);
//                continue;
//            }
//        }
        while(gameController.getGameState(game).equals(GAMESTATE.IN_PROGRESS)){

            gameController.DisplayBoard(game);

            System.out.println("Current Turn: " );

            gameController.MakeMove(game);

            gameController.DisplayBoard(game);

            System.out.println("Do you want to Undo the move : [Y/N]");
            String choice=sc.next();

            if(choice.equals("Y")) {
                gameController.undo(game);
                continue;
            }
        }
        if(gameController.getGameState(game).equals(GAMESTATE.WINNER)){
            gameController.DisplayBoard(game);
            System.out.println("Winner is: " + gameController.getWinner(game).getName());
        }
       else if(gameController.getGameState(game).equals(GAMESTATE.DRAW)) {
            System.out.println("It's a draw!");
        }
        else{
            System.out.println("Game has been terminated!");
        }

    }
}