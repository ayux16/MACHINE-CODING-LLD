package Strategy.BotPlayingStrategies;

import Model.*;

public class EasyBotPlayingStrategy implements BotWinningStrategy{
    @Override
    public Move makeMove(Board board, Player player) {
        //find empty cell just place it
        for(int i=0;i<board.getSize();i++){
            for(int j=0;j<board.getSize();j++){
                if(board.getGrid().get(i).get(j).getCellState()== CELLSTATE.EMPTY){
                    return new Move(new Cell(i,j),player);
                }
            }
        }
        return null;
    }
}
