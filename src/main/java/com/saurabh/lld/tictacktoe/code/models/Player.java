package com.saurabh.lld.tictacktoe.code.models;

import com.saurabh.lld.tictacktoe.code.strategy.PlayerStrategy;

public class Player {
    private final Symbol symbol;
    private final PlayerStrategy playerStrategy;

    public Player(Symbol symbol, PlayerStrategy playerStrategy) {
        this.symbol = symbol;
        this.playerStrategy = playerStrategy;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public PlayerStrategy getPlayerStrategy() {
        return playerStrategy;
    }
}
