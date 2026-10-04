package academy.fiveletters;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.jspecify.annotations.Nullable;

public class GameSession {
    private final String answer;
    private final int maxAttempts;
    private int attemptsUsed;
    private final List<String> attemptsHistory;
    private GameStatus status;
    private final Set<String> dictionaryWords;

    @Nullable
    private GuessResult lastResult;

    private static final int WORD_LENGTH = 5;

    public GameSession(String answer, int maxAttempts, Set<String> dictionaryWords) {
        if (answer == null || answer.length() != WORD_LENGTH) {
            throw new IllegalArgumentException("Ответ должен состоять из " + WORD_LENGTH + " букв");
        }
        if (maxAttempts <= 0) {
            throw new IllegalArgumentException("maxAttempts должен быть больше 0");
        }
        if (dictionaryWords == null || dictionaryWords.isEmpty()) {
            throw new IllegalArgumentException("Словарь не может быть пустым");
        }
        this.answer = answer;
        this.maxAttempts = maxAttempts;
        this.dictionaryWords = Set.copyOf(dictionaryWords);
        this.attemptsUsed = 0;
        this.attemptsHistory = new ArrayList<>();
        this.status = GameStatus.IN_PROGRESS;
        this.lastResult = null;
    }
    //
    public static GameSession startGame(Dictionary dictionary, int maxAttempts, long seed) {
        String word = dictionary.getRandomWord(seed);
        return new GameSession(word, maxAttempts, Set.copyOf(dictionary.getWords()));
    }

    public GuessResult makeGuess(String guess) {
        if (status != GameStatus.IN_PROGRESS) {
            throw new IllegalStateException("Игра уже завершена");
        }
        String normalized = validateGuess(guess);
        GuessResult result = calculateResult(normalized);

        attemptsUsed++;
        attemptsHistory.add(normalized);
        lastResult = result;

        if (result.isWin()) {
            status = GameStatus.WIN;
        } else if (attemptsUsed >= maxAttempts) {
            status = GameStatus.LOSE;
        }
        return result;
    }

    private String validateGuess(String guess) {
        if (guess == null) {
            throw new IllegalArgumentException("Попытка не может быть null");
        }
        String normalized = guess.toLowerCase();
        if (normalized.length() != WORD_LENGTH) {
            throw new IllegalArgumentException("Ввод должен состоять из " + WORD_LENGTH + " букв");
        }
        for (int i = 0; i < normalized.length(); i++) {
            if (!Character.isLetter(normalized.charAt(i))) {
                throw new IllegalArgumentException("Ввод должен содержать только буквы");
            }
        }
        if (!dictionaryWords.contains(normalized)) {
            throw new IllegalArgumentException("Слова '" + normalized + "' нет в словаре");
        }
        return normalized;
    }

    private GuessResult calculateResult(String guess) {
        LetterStatus[] statuses = new LetterStatus[WORD_LENGTH];
        boolean[] used = new boolean[WORD_LENGTH];

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                statuses[i] = LetterStatus.CORRECT;
                used[i] = true;
            }
        }

        for (int i = 0; i < WORD_LENGTH; i++) {
            if (statuses[i] != null) {
                continue; // уже коррект - пропускаем
            }
            char c = guess.charAt(i);
            boolean found = false;
            for (int j = 0; j < WORD_LENGTH; j++) {
                if (!used[j] && answer.charAt(j) == c) {
                    statuses[i] = LetterStatus.PRESENT;
                    used[j] = true;
                    found = true;
                    break;
                }
            }
            if (!found) {
                statuses[i] = LetterStatus.ABSENT;
            }
        }

        return new GuessResult(List.of(statuses));
    }

    public String getAnswer() {
        return answer;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public List<String> getAttemptsHistory() {
        return List.copyOf(attemptsHistory);
    }

    public GameStatus getStatus() {
        return status;
    }

    @Nullable
    public GuessResult getLastResult() {
        return lastResult;
    }
}
