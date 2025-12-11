package com.saurabh.lld.tictacktoe.code.strategy;

import com.saurabh.lld.tictacktoe.code.models.Board;
import com.saurabh.lld.tictacktoe.code.models.Position;

public interface PlayerStrategy {
    Position makeMove(Board board);
}
