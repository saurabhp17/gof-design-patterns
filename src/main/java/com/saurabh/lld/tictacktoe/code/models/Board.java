package com.saurabh.lld.tictacktoe.code.models;

public class Board {

    private final int rows;
    private final int columns;
    private final Symbol[][] grid;

    public Board(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.grid = new Symbol[rows][columns];
        initializeBoard();
    }

    private void initializeBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                grid[i][j] = Symbol.EMPTY;
            }
        }
    }

    public boolean isValidMove(Position pos){
        return pos.row >= 0 && pos.row < rows &&
                pos.col >= 0 && pos.col < columns &&
                grid[pos.row][pos.col] == Symbol.EMPTY;
    }

    public void makeMove(Position pos, Symbol symbol) {
        //TODO: Do we need validation here again?
        if (isValidMove(pos)) {
            grid[pos.row][pos.col] = symbol;
        }
    }

    public boolean checkWin(Symbol symbol) {
        return checkRows(symbol) || checkColumns(symbol) || checkDiagonals(symbol);
    }

    public boolean isFull() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (grid[i][j] == Symbol.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkRows(Symbol symbol) {
        for (int i = 0; i < rows; i++) {
            boolean rowWin = true;
            for (int j = 0; j < columns; j++) {
                if (grid[i][j] != symbol) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) return true;
        }
        return false;
    }

    private boolean checkColumns(Symbol symbol) {
        for (int j = 0; j < columns; j++) {
            boolean colWin = true;
            for (int i = 0; i < rows; i++) {
                if (grid[i][j] != symbol) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) return true;
        }
        return false;
    }

    private boolean checkDiagonals(Symbol symbol) {
        // Main diagonal
        boolean mainDiag = true;
        for (int i = 0; i < Math.min(rows, columns); i++) {
            if (grid[i][i] != symbol) {
                mainDiag = false;
                break;
            }
        }
        if (mainDiag) return true;

        // Anti diagonal
        boolean antiDiag = true;
        for (int i = 0; i < Math.min(rows, columns); i++) {
            if (grid[i][columns - 1 - i] != symbol) {
                antiDiag = false;
                break;
            }
        }
        return antiDiag;
    }

    public void printBoard() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                Symbol symbol = grid[i][j];
                switch (symbol) {
                    case X:
                        System.out.print(" X ");
                        break;
                    case O:
                        System.out.print(" O ");
                        break;
                    case EMPTY:
                    default:
                        System.out.print(" . ");
                }
                if (j < columns - 1) {
                    System.out.print("|");
                }
            }
            System.out.println();
            if (i < rows - 1) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }


}
