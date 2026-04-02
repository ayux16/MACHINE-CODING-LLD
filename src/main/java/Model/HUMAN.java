package Model;

import java.util.Scanner;

public class HUMAN extends Player {

    private int level;

    private Scanner sc=new Scanner(System.in);

    public HUMAN(String name, Symbol symbol, PLAYERTYPE playertype,int level) {
        super(name, symbol, playertype);
        this.level=level;
    }

    @Override
    public Move makeMove() {
        System.out.println("Enter the row number to place your symbol (0-indexed): ");
        int row=sc.nextInt();
        System.out.println("Enter the column number to place your symbol (0-indexed): ");
        int col=sc.nextInt();

        return new Move(new Cell(row,col),this);
    }
}
