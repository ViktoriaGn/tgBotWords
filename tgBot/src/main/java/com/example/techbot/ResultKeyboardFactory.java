package com.example.techbot;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

public class ResultKeyboardFactory {

    public static InlineKeyboardMarkup createAfterAnswerKeyboard() {
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        InlineKeyboardButton nextQuizButton = new InlineKeyboardButton();
        nextQuizButton.setText("🔁 Ещё квиз");
        nextQuizButton.setCallbackData("next_quiz");

        InlineKeyboardButton newWordButton = new InlineKeyboardButton();
        newWordButton.setText("📘 Новое слово");
        newWordButton.setCallbackData("show_word");

        List<InlineKeyboardButton> row = new ArrayList<>();
        row.add(nextQuizButton);
        row.add(newWordButton);

        rows.add(row);

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(rows);

        return markup;
    }
}
