package com.br.samu.sudoko.aplication;


import com.br.samu.sudoko.domain.Game;
import com.br.samu.sudoko.domain.Move;
import com.br.samu.sudoko.domain.ValidationResult;

public class GameService {

    private final Game game;

    public GameService(Game game) {
        this.game = game;
    }

    public ValidationResult play(Move move) {
        return game.applyMove(move);
    }

    public Game getGame() {
        return game;
    }
}
