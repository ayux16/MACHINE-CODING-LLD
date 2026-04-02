package Strategy.BotPlayingStrategies;

import Model.Board;
import Model.Move;
import Model.Player;

public interface BotWinningStrategy {
    public Move makeMove(Board board, Player player);
}
