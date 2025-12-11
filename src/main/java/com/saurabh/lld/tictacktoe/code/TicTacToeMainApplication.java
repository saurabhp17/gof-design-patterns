package com.saurabh.lld.tictacktoe.code;

import com.saurabh.lld.tictacktoe.code.game.impl.TicTacToeGame;
import com.saurabh.lld.tictacktoe.code.models.Player;
import com.saurabh.lld.tictacktoe.code.models.Symbol;
import com.saurabh.lld.tictacktoe.code.strategy.PlayerStrategy;
import com.saurabh.lld.tictacktoe.code.strategy.impl.HumanPlayerStrategy;

public class TicTacToeMainApplication {

    public static void main(String[] args) {
        Player playerX = new Player(Symbol.O, new HumanPlayerStrategy("player1-X"));
        Player playerO = new Player(Symbol.X, new HumanPlayerStrategy("player1-O"));
        TicTacToeGame game = new TicTacToeGame(playerX, playerO, 3, 3);
        game.play();
    }

}
