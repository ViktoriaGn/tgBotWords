package com.example.techbot;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

public class BotApplication {

    public static void main(String[] args) {
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(new EnglishLearningBot());
            System.out.println("Бот успешно запущен.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
