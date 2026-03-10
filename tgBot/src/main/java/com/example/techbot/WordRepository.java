package com.example.techbot;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;

public class WordRepository {
    private final List<Word> words = new ArrayList<>();
    private final Random random = new Random();

    public WordRepository() {
        loadWordsFromResources();
    }

    private void loadWordsFromResources() {
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream("words.txt");

            if (inputStream == null) {
                throw new IllegalStateException("Файл words.txt не найден в resources");
            }

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(Objects.requireNonNull(inputStream), StandardCharsets.UTF_8))) {

                String line;

                while ((line = reader.readLine()) != null) {
                    line = line.trim();

                    if (line.isEmpty()) {
                        continue;
                    }

                    String[] parts = line.split(";");

                    if (parts.length >= 2) {
                        String english = parts[0].trim();
                        String russian = parts[1].trim();

                        if (!english.isEmpty() && !russian.isEmpty()) {
                            words.add(new Word(english, russian));
                        }
                    }
                }
            }

            System.out.println("Загружено слов: " + words.size());

        } catch (Exception e) {
            System.out.println("Ошибка загрузки слов: " + e.getMessage());
        }
    }

    public Word getRandomWord() {
        if (words.isEmpty()) {
            return null;
        }
        return words.get(random.nextInt(words.size()));
    }

    public List<Word> getAllWords() {
        return words;
    }

    public List<String> getQuizOptions(Word correctWord, int count) {
        Set<String> options = new LinkedHashSet<>();

        if (correctWord == null) {
            return new ArrayList<>();
        }

        options.add(correctWord.getRussian());

        if (words.size() <= count) {
            for (Word word : words) {
                options.add(word.getRussian());
            }
        } else {
            while (options.size() < count) {
                Word randomWord = getRandomWord();
                if (randomWord != null) {
                    options.add(randomWord.getRussian());
                }
            }
        }

        List<String> result = new ArrayList<>(options);
        Collections.shuffle(result);
        return result;
    }
}