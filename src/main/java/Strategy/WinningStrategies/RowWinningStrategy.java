package Strategy.WinningStrategies;

import Model.*;

import java.util.HashMap;
import java.util.Map;

public class RowWinningStrategy implements winningStrategy {
    private Map<Integer,Map<Character,Integer>> rowMap=new HashMap<>();
    @Override
    public boolean checkWinner(Board board, Move move) {
        Cell cell= move.getCell();
        int row=cell.getRow();
        if(!rowMap.containsKey(row)){
            rowMap.put(row,new HashMap<>());
        }
        Map<Character,Integer> rowMap1=rowMap.get(row);
        if(!rowMap1.containsKey(cell.getSymbol())) {
            rowMap1.put(cell.getSymbol().getSymbol(), 0);
        }
        Character ch = cell.getSymbol().getSymbol();
        rowMap1.put(ch, rowMap1.get(ch) + 1);
//        rowMap1.put(cell.getSymbol().getSymbol(),rowMap1.get(cell.getSymbol())+1);
        if(rowMap1.get(ch)==board.getSize()){
            return true;
        }
        return false;
    }

    @Override
    public void handleUndo(Board board, Move move) {
        Cell cell= move.getCell();
        int row=cell.getRow();
        Character ch=move.getPlayer().getSymbol().getSymbol();

        rowMap.get(row).put(ch,rowMap.get(row).get(ch)-1);
    }
}
