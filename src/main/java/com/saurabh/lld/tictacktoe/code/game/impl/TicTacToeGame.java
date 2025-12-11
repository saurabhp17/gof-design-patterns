package com.saurabh.lld.tictacktoe.code.game.impl;

import com.saurabh.lld.tictacktoe.code.game.BoardGame;
import com.saurabh.lld.tictacktoe.code.models.Board;
import com.saurabh.lld.tictacktoe.code.models.Player;
import com.saurabh.lld.tictacktoe.code.models.Position;
import com.saurabh.lld.tictacktoe.code.strategy.PlayerStrategy;

public class TicTacToeGame implements BoardGame {

    private final Board board;
    private final Player playerX;
    private final Player playerO;
    private Player currentPlayer;

    public TicTacToeGame(Player playerX, Player playerO, int rows, int columns) {
        this.playerX = playerX;
        this.playerO = playerO;
        this.board = new Board(rows, columns);
        this.currentPlayer = playerX;
    }

    @Override
    public void play(){
        System.out.println("Starting the Game.......");
        board.printBoard();

        while (true){
            Position position = currentPlayer.getPlayerStrategy().makeMove(board);
            board.makeMove(position, currentPlayer.getSymbol());
            board.printBoard();

            if(board.checkWin(currentPlayer.getSymbol())){
                System.out.println("Player "+ currentPlayer.getSymbol() + " Wins!");
                break;
            }

            if(board.isFull()){
                System.out.println("Game draw......");
                break;
            }

            switchPlayers();

        }

    }

    private void switchPlayers() {
        currentPlayer = (currentPlayer == playerO) ? playerX : playerO;
    }
}
