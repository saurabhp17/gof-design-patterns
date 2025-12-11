package com.saurabh.lld.tictacktoe.code.states;

import com.saurabh.lld.tictacktoe.code.models.Player;

public interface GameState {

    void next(GameContext context, Player player , boolean hasWon);
    boolean isGameOver();
}
