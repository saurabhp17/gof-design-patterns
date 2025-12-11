package com.saurabh.lld.tictacktoe.code.strategy.impl;

import com.saurabh.lld.tictacktoe.code.models.Board;
import com.saurabh.lld.tictacktoe.code.models.Position;
import com.saurabh.lld.tictacktoe.code.strategy.PlayerStrategy;

import java.util.Scanner;

public class HumanPlayerStrategy implements PlayerStrategy {

    private final Scanner scanner;
    private final String playerName;

    public HumanPlayerStrategy(String playerName) {
        this.playerName = playerName;
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Position makeMove(Board board) {

        while (true){
            System.out.printf("%s, enter your move (row [0-2] and column [0-2]): ", playerName);
            try{
                int rowScan = scanner.nextInt();
                int colScan = scanner.nextInt();
                Position move = new Position(rowScan, colScan);

                if(board.isValidMove(move)){
                    return move;
                }
                System.out.println("Invalid Move. Try Again!");
            }catch (Exception e){
                System.out.println("Invalid Input. Please input row and column as numbers.");
                scanner.nextLine();
            }
        }

    }

    public String getPlayerName(){
        return this.playerName;
    }
}
