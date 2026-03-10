package com.example.techbot;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MessageHandler {
    private final WordRepository wordRepository = new WordRepository();
    private final Map<Long, UserSession> sessions = new HashMap<>();
    private final Map<Long, Integer> correctAnswers = new HashMap<>();
    private final Map<Long, Integer> wrongAnswers = new HashMap<>();

    public BotResponse handleMessage(long userId, String text) {

        if (text == null) {
            return BotResponse.simple("Пустое сообщение.");
        }

        text = text.trim();

        sessions.putIfAbsent(userId, new UserSession());
        correctAnswers.putIfAbsent(userId, 0);
        wrongAnswers.putIfAbsent(userId, 0);

        if (text.equals("/start")) {
            return BotResponse.simple("""
                    Привет! 👋
                    Я бот для изучения технического английского языка.

                    Используй кнопки ниже:
                    📘 Новое слово
                    🧠 Квиз
                    📊 Статистика
                    ❓ Помощь
                    """);
        }

        if (text.equals("❓ Помощь") || text.equals("/help")) {
            return BotResponse.simple("""
                    Доступные действия:
                    📘 Новое слово - показать слово и перевод
                    🧠 Квиз - тест с вариантами ответов
                    📊 Статистика - результаты
                    ❓ Помощь - справка
                    """);
        }

        if (text.equals("📘 Новое слово") || text.equals("/word")) {

            Word word = wordRepository.getRandomWord();

            if (word == null) {
                return BotResponse.simple("Список слов пуст.");
            }

            return BotResponse.simple(
                    "📘 Слово: " + word.getEnglish() +
                            "\n🇷🇺 Перевод: " + word.getRussian()
            );
        }

        if (text.equals("🧠 Квиз") || text.equals("/quiz")) {

            Word word = wordRepository.getRandomWord();

            if (word == null) {
                return BotResponse.simple("Нет слов для теста.");
            }

            List<String> options = wordRepository.getQuizOptions(word, 4);

            UserSession session = sessions.get(userId);
            session.setCurrentWord(word);
            session.setCurrentOptions(options);
            session.setWaitingForAnswer(true);

            return BotResponse.quiz(
                    "🧠 Переведи слово: " + word.getEnglish(),
                    InlineKeyboardFactory.createQuizOptionsKeyboard(options)
            );
        }

        if (text.equals("📊 Статистика") || text.equals("/stats")) {
            return BotResponse.simple(
                    "📊 Статистика:\n" +
                            "✅ Правильных: " + correctAnswers.get(userId) +
                            "\n❌ Неправильных: " + wrongAnswers.get(userId)
            );
        }

        return BotResponse.simple("Неизвестная команда. Нажми ❓ Помощь.");
    }

    public BotResponse handleQuizAnswer(long userId, String answer) {

        sessions.putIfAbsent(userId, new UserSession());
        correctAnswers.putIfAbsent(userId, 0);
        wrongAnswers.putIfAbsent(userId, 0);

        UserSession session = sessions.get(userId);

        if (!session.isWaitingForAnswer() || session.getCurrentWord() == null) {
            return BotResponse.simple("Сначала начни квиз через кнопку 🧠 Квиз.");
        }

        String englishWord = session.getCurrentWord().getEnglish();
        String correct = session.getCurrentWord().getRussian();

        session.clearQuizState();

        if (answer.equalsIgnoreCase(correct)) {

            correctAnswers.put(userId, correctAnswers.get(userId) + 1);

            return BotResponse.withInlineKeyboard(
                    "✅ Верно!\n\n" +
                            "📘 Слово: " + englishWord +
                            "\n🇷🇺 Перевод: " + correct +
                            "\n\nМолодец!",
                    ResultKeyboardFactory.createAfterAnswerKeyboard()
            );

        } else {

            wrongAnswers.put(userId, wrongAnswers.get(userId) + 1);

            return BotResponse.withInlineKeyboard(
                    "❌ Неверно.\n\n" +
                            "📘 Слово: " + englishWord +
                            "\n🇷🇺 Правильный ответ: " + correct +
                            "\n\nПопробуй ещё раз.",
                    ResultKeyboardFactory.createAfterAnswerKeyboard()
            );
        }
    }
}