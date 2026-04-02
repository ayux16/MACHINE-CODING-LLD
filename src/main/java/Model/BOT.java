package Model;

import Strategy.BotPlayingFactoryStrategy.BotPlayingSimpleFactory;
import Strategy.BotPlayingStrategies.BotWinningStrategy;

public class BOT extends Player {
    private BOTDIFFICULTYLEVEL difficultyLevel;

    public BOT(String name, Symbol symbol, PLAYERTYPE playertype,BOTDIFFICULTYLEVEL difficultyLevel) {
        super(name, symbol, playertype);
        this.difficultyLevel=difficultyLevel;
    }

    @Override
    public Move makeMove() {
        //bot should be calling this make move methord using the strategy
        //as of now we only have difficulty level so we need to create a method
        //using the difficulty level we need to call the particular strategy and then that strategy will return the move and we will return that move from here
        //we can use factory pattern to create the strategy object based on the difficulty level and then call the make move method of that strategy object and return the move from here
       return BotPlayingSimpleFactory
               .getBotPlayingStrategy(difficultyLevel)
               .makeMove(
                       getGame().getBoard(),
                       this
               );
    }
}
