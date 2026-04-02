package Strategy.WinningStrategies;

import Model.Board;
import Model.Cell;
import Model.Move;
import Model.Symbol;

import java.util.HashMap;
import java.util.Map;

public class DiagonalWinningStrategy implements winningStrategy {

    private Map<Symbol,Integer> leftDiagonalMap=new HashMap<>();
    private Map<Symbol,Integer> rightDiagonalMap=new HashMap<>();
    @Override
    public boolean checkWinner(Board board, Move move) {

        int row = move.getCell().getRow();
        int col = move.getCell().getColumn();
        Symbol symbol = move.getPlayer().getSymbol();

        if (row == col) {
            leftDiagonalMap.put(symbol, leftDiagonalMap.getOrDefault(symbol, 0) + 1);

            if (leftDiagonalMap.get(symbol) == board.getSize()) {
                return true;
            }
        }

        if (row + col == board.getSize() - 1) {
            rightDiagonalMap.put(symbol, rightDiagonalMap.getOrDefault(symbol, 0) + 1);

            if (rightDiagonalMap.get(symbol) == board.getSize()) {
                return true;
            }
        }

        return false;
    }

    @Override
    public void handleUndo(Board board, Move move) {

    }
}
