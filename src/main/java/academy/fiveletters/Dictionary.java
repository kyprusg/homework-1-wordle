package academy.fiveletters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Dictionary {

    private static final int MIN_WORDS_COUNT = 50;
    private static final int WORD_LENGTH = 5;

    private final List<String> words;

    public Dictionary() {
        InputStream is = getClass().getClassLoader().getResourceAsStream("dictionary.txt");

        if (is == null) {
            throw new IllegalStateException("Файл dictionary.txt не найден в ресурсах!");
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            this.words = reader.lines()
                    .map(String::trim)
                    .filter(line -> !line.isEmpty() && !line.startsWith("#"))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении словаря", e);
        }

        validate();
    }

    public Dictionary(List<String> words) {
        if (words == null) {
            throw new IllegalArgumentException("Словарь не может быть null");
        }
        this.words = List.copyOf(words);
        validate();
    }

    private void validate() {
        if (words.size() < MIN_WORDS_COUNT) {
            throw new IllegalArgumentException(
                    "Словарь должен содержать минимум " + MIN_WORDS_COUNT + " слов, а найдено: " + words.size());
        }
        for (String word : words) {
            if (word == null || word.length() != WORD_LENGTH) {
                throw new IllegalArgumentException(
                        "Все слова должны состоять из " + WORD_LENGTH + " букв! Найдено: " + word);
            }
        }
    }

    public String getRandomWord(long seed) {
        Random random = new Random(seed);
        int index = random.nextInt(words.size());
        return words.get(index);
    }

    public List<String> getWords() {
        return words;
    }
}
