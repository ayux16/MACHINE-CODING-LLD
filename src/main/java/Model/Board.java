package Model;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int size;
    private List<List<Cell>> board;




    public Board(int size) {
        this.size=size;
        this.board=new ArrayList<>();
        for(int i=0;i<size;i++){
            //populating board with empty cells
            board.add(new ArrayList<>());
            for(int j=0;j<size;j++){
               board.get(i).add(new Cell(i,j));
            }
        }
    }

    public void display(){
        for (int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                board.get(i).get(j).Display();
            }
            System.out.println();
        }
    }
    public List<List<Cell>> getGrid() {
        return board;
    }

    public void setGrid(List<List<Cell>> grid) {
        this.board = grid;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}
