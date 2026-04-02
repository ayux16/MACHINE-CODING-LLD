package Model;

public class Cell {
    private int row;
    private int column;
    private Symbol symbol;
    private Player player;
    private CELLSTATE cellState;

    public CELLSTATE getCellState(){
        return cellState;
    }

    public void setCellState(CELLSTATE cellState) {
        this.cellState = cellState;
    }

    public int getRow() {
        return row;
    }

    public void Display(){
        if(cellState==CELLSTATE.EMPTY) {
            System.out.print("| - |");
        }
        else if(cellState==CELLSTATE.FILLED) {
            System.out.print(" | "+symbol.getSymbol()+" | ");
        }
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public Cell(int row,int col){
        this.row=row;
        this.column=col;
        this.cellState=CELLSTATE.EMPTY;
        this.symbol=null;
    }
}
