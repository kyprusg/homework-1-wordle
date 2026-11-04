package academy.fiveletters;

// Форматирование вывода игры
public final class GameRenderer {

    private static final String CORRECT_SYMBOL = "\u2705";
    private static final String PRESENT_SYMBOL = "\uD83D\uDFE1";
    private static final String ABSENT_SYMBOL = "\u274C";

    private static final int MOD_10 = 10;
    private static final int MOD_100 = 100;
    private static final int TEENS_FROM = 11;
    private static final int TEENS_TO = 14;
    private static final int FEW_FROM = 2;
    private static final int FEW_TO = 4;

    private static final String PREFIX_ATTEMPTS_LEFT = "Осталось попыток: ";
    private static final String PREFIX_WIN = "Победа! Слово угадано за ";
    private static final String PREFIX_LOSS = "Неудача. Загаданное слово: ";
    private static final String PREFIX_ERROR = "Ошибка: ";
    private static final String SPACE = " ";

    private GameRenderer() {}

    /** Строка результата попытки: символы раскраски и введённое слово. */
    public static String renderGuess(String guess, GuessResult result) {
        StringBuilder sb = new StringBuilder();
        for (LetterStatus status : result.getStatuses()) {
            sb.append(symbolFor(status));
        }
        sb.append(' ').append(guess);
        return sb.toString();
    }

    // Строка «Осталось попыток: N».
    public static String renderAttemptsLeft(int attemptsLeft) {
        return PREFIX_ATTEMPTS_LEFT + attemptsLeft;
    }

    // Финальное сообщение при победе.
    public static String renderWin(int attemptsUsed) {
        return PREFIX_WIN + attemptsUsed + SPACE + attemptsWord(attemptsUsed);
    }

    // Финальное сообщение при поражении.
    public static String renderLoss(String answer) {
        return PREFIX_LOSS + answer;
    }

    // Сообщение об ошибке ввода.
    public static String renderError(String message) {
        return PREFIX_ERROR + message;
    }

    private static String symbolFor(LetterStatus status) {
        return switch (status) {
            case CORRECT -> CORRECT_SYMBOL;
            case PRESENT -> PRESENT_SYMBOL;
            case ABSENT -> ABSENT_SYMBOL;
        };
    }

    private static String attemptsWord(int count) {
        int mod10 = count % MOD_10;
        int mod100 = count % MOD_100;
        if (mod100 >= TEENS_FROM && mod100 <= TEENS_TO) {
            return "попыток";
        }
        if (mod10 == 1) {
            return "попытку";
        }
        if (mod10 >= FEW_FROM && mod10 <= FEW_TO) {
            return "попытки";
        }
        return "попыток";
    }
}
