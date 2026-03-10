package com.example.techbot;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;

public class BotResponse {

    private final String text;
    private final InlineKeyboardMarkup inlineKeyboard;
    private final boolean useMainKeyboard;

    public BotResponse(String text, InlineKeyboardMarkup inlineKeyboard, boolean useMainKeyboard) {
        this.text = text;
        this.inlineKeyboard = inlineKeyboard;
        this.useMainKeyboard = useMainKeyboard;
    }

    public static BotResponse simple(String text) {
        return new BotResponse(text, null, true);
    }

    public static BotResponse quiz(String text, InlineKeyboardMarkup keyboard) {
        return new BotResponse(text, keyboard, true);
    }

    public static BotResponse withInlineKeyboard(String text, InlineKeyboardMarkup keyboard) {
        return new BotResponse(text, keyboard, true);
    }

    public String getText() {
        return text;
    }

    public InlineKeyboardMarkup getInlineKeyboard() {
        return inlineKeyboard;
    }

    public boolean isUseMainKeyboard() {
        return useMainKeyboard;
    }
}
