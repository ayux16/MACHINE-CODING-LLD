package Model;

public abstract class Player {
    private String name;
    private Symbol symbol;
    private PLAYERTYPE playertype;

    private Game game;

    public void setGame(Game game) {
        this.game = game;
    }

    public Game getGame() {
        return game;
    }
    public String getName() {
        return name;
    }

    public Player(String name, Symbol symbol, PLAYERTYPE playertype) {
        this.name = name;
        this.symbol = symbol;
        this.playertype=playertype;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public PLAYERTYPE getPlayerType() {
        return playertype;
    }

    public void setPlayertype(PLAYERTYPE playertype) {
        this.playertype = playertype;
    }

    public abstract Move makeMove();
}
