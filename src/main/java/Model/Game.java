package Model;

import Strategy.WinningStrategies.winningStrategy;

import java.util.ArrayList;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private Player winner;
    private List<Move> moves;
    private int NextPlayerIndex;
    private List<winningStrategy> winningStrategies;
    private GAMESTATE gamestate;

    public Board getBoard() {
        return board;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public GAMESTATE getGamestate() {
        return gamestate;
    }

    public void DisplayBoard(){
        board.display();
    }

    private Game(Builder builder){
        this.board=builder.board;
        this.moves=builder.moves;
        this.gamestate=builder.gamestate;
        this.winner=builder.winner;
        this.players=builder.players;
        this.NextPlayerIndex=builder.NextPlayerIndex;
        this.winningStrategies=builder.winningStrategies;
    }
    public static class Builder{
        private Board board;
        private List<Player> players;
        private Player winner;
        private List<Move> moves;
        private int NextPlayerIndex;
        private List<winningStrategy> winningStrategies;
        private GAMESTATE gamestate;

        public Board getBoard() {
            return board;
        }

        public Builder setBoard(Board board) {
            this.board = board;
            return this;
        }

        public List<Player> getPlayers() {
            return players;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = new ArrayList<>(players); // defensive copy
            return this;
        }

        public Player getWinner() {
            return winner;
        }

        public Builder setWinner(Player winner) {
            this.winner = winner;
            return this;
        }

        public List<Move> getMoves() {
            return moves;
        }

        public Builder setMoves(List<Move> moves) {
            this.moves = moves;
            return this;
        }

        public int getNextPlayerIndex() {
            return NextPlayerIndex;
        }

        public Builder setNextPlayerIndex(int nextPlayerIndex) {
            NextPlayerIndex = nextPlayerIndex;
            return this;
        }

        public List<winningStrategy> getWinningStrategies() {
            return winningStrategies;
        }

        public Builder setWinningStrategies(List<winningStrategy> winningStrategies) {
            this.winningStrategies = winningStrategies;
            return this;
        }

        public GAMESTATE getGamestate() {
            return gamestate;
        }

        public Builder setGamestate(GAMESTATE gamestate) {
            this.gamestate = gamestate;
            return this;
        }
        public Game build(){
            if(board==null || players==null || gamestate==null || winningStrategies==null){
                throw new IllegalStateException("Board, Players, GameState and WinningStrategies cannot be null");
            }

            Game game = new Game(this);

            for (Player player : game.players) {
                player.setGame(game);
            }
            // default moves list
            if (game.moves == null) {
                game.moves = new ArrayList<>();
            }

            // default player index
            if (game.NextPlayerIndex >= game.players.size()) {
                game.NextPlayerIndex = 0;
            }

            return game;

        }


    }
    public void makeMove(){
        Player currentPlayer=players.get(NextPlayerIndex);
        System.out.println("Its "+currentPlayer.getName()+"'s turn");
        System.out.println("Player Symbol is: "+currentPlayer.getSymbol());
        Move move;
        while (true) {
            move = currentPlayer.makeMove();

            if (validateMove(move)) {
                break;
            }

            System.out.println("Invalid Move, Try Again!");
        }
        updateGameState(move);
        //we need to check if we have winner or not;
        if(checkWinner(move)){
            winner= move.getPlayer();
            gamestate=GAMESTATE.WINNER;
        }
        else if(checkDraw(move)){
            gamestate=GAMESTATE.DRAW;
            winner=null;
        }
    }

    public boolean checkDraw(Move move){
        return board.getSize()* board.getSize()==moves.size();
    }
    public boolean validateMove(Move move){
        Cell cell=move.getCell();
        int row=cell.getRow();
        int col=cell.getColumn();
        if(row<0 || row>=board.getSize() || col<0 || col>=board.getSize()){
            return false;
        }
        Cell boardCell = board.getGrid().get(row).get(col);
        return boardCell.getCellState().equals(CELLSTATE.EMPTY);
    }
    public void updateGameState(Move move){
        int row=move.getCell().getRow();
        int col=move.getCell().getColumn();

        Cell cellToChange=board.getGrid().get(row).get(col);
        cellToChange.setCellState(CELLSTATE.FILLED);
        cellToChange.setSymbol(move.getPlayer().getSymbol());

        move.setCell(cellToChange);
        moves.add(move);
        NextPlayerIndex++;
        NextPlayerIndex=NextPlayerIndex%players.size();
    }
    public boolean checkWinner(Move move){
        for(winningStrategy winningStr : winningStrategies){
            if(winningStr.checkWinner(board, move)){
                return true;
            }
        }
        return false;
    }

    public void undo(){
        if(moves.size()==0){
            System.out.println("No moves to undo!");
            return;
        }
        Move LastMove=moves.get(moves.size()-1);
        moves.remove(moves.size()-1);

        LastMove.getCell().setCellState(CELLSTATE.EMPTY);
        LastMove.getCell().setSymbol(null);

//        NextPlayerIndex--;
//        NextPlayerIndex= (NextPlayerIndex + players.size()) % players.size(); // to handle negative index
        if (moves.size() == 0) {
            NextPlayerIndex = 0;
        } else {
            Move lastRemainingMove = moves.get(moves.size() - 1);
            Player lastPlayer = lastRemainingMove.getPlayer();

            NextPlayerIndex = (players.indexOf(lastPlayer) + 1) % players.size();
        }
        for (winningStrategy strategy : winningStrategies) {
            strategy.handleUndo(board, LastMove);
        }
        gamestate=GAMESTATE.IN_PROGRESS;

        setWinner(null);
    }
}
