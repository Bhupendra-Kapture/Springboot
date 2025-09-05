package com.projects.BlackJack.model;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    public List<Integer> playerCards = new ArrayList<>();
    public List<Integer> dealerCards = new ArrayList<>();
    public boolean playerTurn = true;
    public boolean gameOver = false;
    public String message = "";

    public int getPlayerTotal() {
        return playerCards.stream().mapToInt(Integer::intValue).sum();
    }

    public int getDealerTotal() {
        return dealerCards.stream().mapToInt(Integer::intValue).sum();
    }

    public Integer getDealerVisibleCard() {
        return dealerCards.isEmpty() ? null : dealerCards.get(0);
    }
}
