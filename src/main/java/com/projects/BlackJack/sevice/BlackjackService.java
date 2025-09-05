package com.projects.BlackJack.sevice;

import com.projects.BlackJack.model.GameState;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class BlackjackService {
    private final Random rand = new Random();

    public void startGame(GameState game) {
        game.playerCards.clear();
        game.dealerCards.clear();
        game.playerTurn = true;
        game.gameOver = false;
        game.message = "";

        // Initial cards
        game.playerCards.add(drawCard());
        game.playerCards.add(drawCard());

        game.dealerCards.add(drawCard());
        game.dealerCards.add(drawCard());

        if (game.getPlayerTotal() == 21) {
            game.playerTurn = false;
            gameOver(game);
        }
    }

    public void playerHit(GameState game) {
        if (game.playerTurn && !game.gameOver) {
            game.playerCards.add(drawCard());
            if (game.getPlayerTotal() > 21) {
                game.playerTurn = false;
                game.message = "You busted! Dealer wins.";
                game.gameOver = true;
            }
        }
    }

    public void playerStay(GameState game) {
        game.playerTurn = false;
        gameOver(game);
    }

    private void gameOver(GameState game) {
        // Dealer's turn
        while (game.getDealerTotal() < 17) {
            game.dealerCards.add(drawCard());
        }

        int playerTotal = game.getPlayerTotal();
        int dealerTotal = game.getDealerTotal();

        if (dealerTotal > 21) {
            game.message = "Dealer busted! You win!";
        } else if (dealerTotal > playerTotal) {
            game.message = "Dealer wins.";
        } else if (dealerTotal == playerTotal) {
            game.message = "It's a tie! Dealer wins.";
        } else {
            game.message = "You win!";
        }

        game.gameOver = true;
    }

    private int drawCard() {
        return rand.nextInt(10) + 2;
    }
}
