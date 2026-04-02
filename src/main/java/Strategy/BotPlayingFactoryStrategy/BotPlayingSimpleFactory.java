package Strategy.BotPlayingFactoryStrategy;

import Model.BOTDIFFICULTYLEVEL;
import Strategy.BotPlayingStrategies.BotWinningStrategy;
import Strategy.BotPlayingStrategies.EasyBotPlayingStrategy;
import Strategy.BotPlayingStrategies.HardBotPlayingStrategy;
import Strategy.BotPlayingStrategies.MediumBotPlayingStrategy;

public class BotPlayingSimpleFactory {
    public static BotWinningStrategy getBotPlayingStrategy(BOTDIFFICULTYLEVEL botdifficultylevel){
        if(botdifficultylevel==BOTDIFFICULTYLEVEL.EASY){
            return new EasyBotPlayingStrategy();
        }
        else if(botdifficultylevel==BOTDIFFICULTYLEVEL.MEDIUM){
            return new MediumBotPlayingStrategy();
        }
        else{
            return new HardBotPlayingStrategy();
        }
    }
}
