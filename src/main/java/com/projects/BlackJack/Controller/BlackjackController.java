package com.projects.BlackJack.Controller;

import com.projects.BlackJack.model.GameState;
import com.projects.BlackJack.sevice.BlackjackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/blackjack")
public class BlackjackController {

    @Autowired
    private BlackjackService blackjackService;

    @GetMapping
    public String home(HttpSession session, Model model) {
        GameState game = getGame(session);
        model.addAttribute("game", game);
        return "blackjack";
    }

    @PostMapping("/start")
    public String startGame(HttpSession session) {
        GameState game = new GameState();
        blackjackService.startGame(game);
        session.setAttribute("game", game);
        return "redirect:/blackjack";
    }

    @PostMapping("/hit")
    public String hit(HttpSession session) {
        GameState game = getGame(session);
        blackjackService.playerHit(game);
        return "redirect:/blackjack";
    }

    @PostMapping("/stay")
    public String stay(HttpSession session) {
        GameState game = getGame(session);
        blackjackService.playerStay(game);
        return "redirect:/blackjack";
    }

    private GameState getGame(HttpSession session) {
        GameState game = (GameState) session.getAttribute("game");
        if (game == null) {
            game = new GameState();
            session.setAttribute("game", game);
        }
        return game;
    }
}
