package Strategy.WinningStrategies;

import Model.Cell;
import Model.Move;
import Model.Symbol;
import Model.Board;

import java.util.HashMap;
import java.util.Map;

public class ColumnWinningStrategy implements winningStrategy {
    Map<Integer,Map<Character,Integer>> hm=new HashMap<>();
    @Override
    public boolean checkWinner(Board board, Move move) {
        Cell cell= move.getCell();
        int col=cell.getColumn();
        if(!hm.containsKey(col)){
            hm.put(col,new HashMap<>());
        }
        Map<Character,Integer> colMap=hm.get(col);
        if(!colMap.containsKey(cell.getSymbol())){
            colMap.put(cell.getSymbol().getSymbol(),0);
        }
        Character ch=cell.getSymbol().getSymbol();
        colMap.put(ch,colMap.get(ch)+1);
         if(colMap.get(ch)==board.getSize()){
             return true;
        }
        return false;
    }

    @Override
    public void handleUndo(Board board, Move move) {
        Cell cell= move.getCell();
        int col=cell.getColumn();
        Character ch=move.getPlayer().getSymbol().getSymbol();
        hm.get(col).put(ch,hm.get(col).get(ch)-1);
    }
}
