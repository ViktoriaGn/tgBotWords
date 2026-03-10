package com.example.techbot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.AnswerCallbackQuery;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.EditMessageReplyMarkup;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;

public class EnglishLearningBot extends TelegramLongPollingBot {

    private final MessageHandler messageHandler = new MessageHandler();

    @Override
    public String getBotUsername() {
        String username = System.getenv("BOT_USERNAME");

        if (username == null || username.isEmpty()) {
            throw new IllegalStateException("Переменная окружения BOT_USERNAME не установлена");
        }

        return username;
    }

    @Override
    public String getBotToken() {
        String token = System.getenv("BOT_TOKEN");

        if (token == null || token.isEmpty()) {
            throw new IllegalStateException("Переменная окружения BOT_TOKEN не установлена");
        }

        return token;
    }

    @Override
    public void onUpdateReceived(Update update) {
        try {
            if (update.hasMessage() && update.getMessage().hasText()) {

                long chatId = update.getMessage().getChatId();
                long userId = update.getMessage().getFrom().getId();
                String text = update.getMessage().getText();

                BotResponse response = messageHandler.handleMessage(userId, text);
                sendResponse(chatId, response);
            }

            if (update.hasCallbackQuery()) {
                handleCallback(update.getCallbackQuery());
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleCallback(CallbackQuery callbackQuery) throws Exception {

        long chatId = callbackQuery.getMessage().getChatId();
        long userId = callbackQuery.getFrom().getId();
        String data = callbackQuery.getData();

        AnswerCallbackQuery answerCallbackQuery = new AnswerCallbackQuery();
        answerCallbackQuery.setCallbackQueryId(callbackQuery.getId());
        execute(answerCallbackQuery);

        if (data != null && data.startsWith("quiz_answer:")) {

            String answer = data.substring("quiz_answer:".length());
            BotResponse response = messageHandler.handleQuizAnswer(userId, answer);

            EditMessageReplyMarkup editMarkup = new EditMessageReplyMarkup();
            editMarkup.setChatId(String.valueOf(chatId));
            editMarkup.setMessageId(callbackQuery.getMessage().getMessageId());
            editMarkup.setReplyMarkup(null);
            execute(editMarkup);

            sendResponse(chatId, response);
            return;
        }

        if ("next_quiz".equals(data)) {
            sendResponse(chatId, messageHandler.handleMessage(userId, "🧠 Квиз"));
            return;
        }

        if ("show_word".equals(data)) {
            sendResponse(chatId, messageHandler.handleMessage(userId, "📘 Новое слово"));
        }
    }

    private void sendResponse(long chatId, BotResponse response) throws Exception {

        SendMessage message = new SendMessage();
        message.setChatId(String.valueOf(chatId));
        message.setText(response.getText());

        if (response.getInlineKeyboard() != null) {
            message.setReplyMarkup(response.getInlineKeyboard());
        } else if (response.isUseMainKeyboard()) {
            message.setReplyMarkup(KeyboardFactory.createMainMenuKeyboard());
        }

        execute(message);
    }
}