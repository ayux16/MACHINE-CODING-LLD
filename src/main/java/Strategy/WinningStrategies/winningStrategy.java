package Strategy.WinningStrategies;

import Model.Move;
import Model.Board;

public interface winningStrategy {
    abstract boolean checkWinner(Board board, Move move);
    void handleUndo(Board board, Move move);
}
