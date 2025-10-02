package com.example.demo.controller;

import java.util.Random;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.GameState;

@RestController
@RequestMapping("/api/game")
public class GameController {

    private int currentCard = new Random().nextInt(10) + 1;
    private int score = 0;

    @GetMapping("/start")
    public GameState start() {
        currentCard = new Random().nextInt(10) + 1;
        score = 0;
        return new GameState(currentCard, score, "ゲーム開始！");
    }

    @PostMapping("/guess")
    public GameState guess(@RequestParam String choice) {
        Random random = new Random();
        int nextCard;
        do {
            nextCard = random.nextInt(10) + 1;
        } while (nextCard == currentCard); // 同じカードが出ないようにする

        String message;

        if ((choice.equals("high") && nextCard > currentCard) ||
            (choice.equals("low") && nextCard < currentCard)) {
            score++;
            message = "🎉 正解！";
        } else {
            score = 0;
            message = "❌ 不正解…";
        }
        
        currentCard = nextCard;
        return new GameState(currentCard, score, message);
    }
}