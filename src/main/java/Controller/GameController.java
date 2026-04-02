package Controller;

import Model.*;
import Strategy.WinningStrategies.winningStrategy;

import java.util.ArrayList;
import java.util.List;

public class GameController {

    public Game startGame(int size, List<Player> player, List<winningStrategy> winningStrategies) {
        //Logic to start the game
        return new Game.Builder()
                .setBoard(new Board(size))
                .setPlayers(player)
                .setGamestate(GAMESTATE.IN_PROGRESS)
                .setWinningStrategies(winningStrategies)
                .setNextPlayerIndex(0)
                .setMoves(new ArrayList<>())
                .setWinner(null)
                .build();
    }
    public GAMESTATE getGameState(Game game){

        return game.getGamestate();
    }
    public void MakeMove(Game game){
        game.makeMove();
    }
    public Player getWinner(Game game){
        return game.getWinner();
    }

    public void DisplayBoard(Game game){
        game.DisplayBoard();
    }

    public void undo(Game game){
        game.undo();
    }

}
/*

StartGame
MakeMove
getWinner
checkState
DisplayBoard
Undo
 */