package academy.fiveletters;

import org.jspecify.annotations.Nullable;

/**
 * Поддерживается единственный детерминированный режим для автопроверки:
 *{@code check --answer <word> --guess <word>}
**/
public final class AppConfig {

    public static final int DEFAULT_MAX_ATTEMPTS = 6;

    private static final String CHECK_COMMAND = "check";
    private static final String FLAG_ANSWER = "--answer";
    private static final String FLAG_GUESS = "--guess";

    @Nullable
    private final String answer;

    @Nullable
    private final String guess;

    private final boolean checkMode;

    private AppConfig(
        @Nullable String answer,
        @Nullable String guess,
        boolean checkMode) {
        this.answer = answer;
        this.guess = guess;
        this.checkMode = checkMode;
    }

    //Настройки для интерактивного режима
    public static AppConfig interactive() {
        return new AppConfig(null, null, false);
    }

    //Разбираем аргументы командной строки
    public static AppConfig parse(String[] args) {
        if (args.length == 0) {
            return interactive();
        }

        if (!CHECK_COMMAND.equals(args[0])) {
            throw new IllegalArgumentException(
                "Неизвестная команда: " + args[0] + ". Ожидается 'check' или ничего.");
        }

        String answer = null;
        String guess = null;

        int i = 1;
        while (i < args.length) {
            String arg = args[i];
            switch (arg) {
                case FLAG_ANSWER -> {
                    i++;
                    answer = requireValue(args, i, FLAG_ANSWER);
                }
                case FLAG_GUESS -> {
                    i++;
                    guess = requireValue(args, i, FLAG_GUESS);
                }
                default -> throw new IllegalArgumentException("Неизвестный аргумент: " + arg);
            }
            i++;
        }

        if (answer == null) {
            throw new IllegalArgumentException(
                "В режиме check обязателен флаг " + FLAG_ANSWER);
        }
        if (guess == null) {
            throw new IllegalArgumentException(
                "В режиме check обязателен флаг " + FLAG_GUESS);
        }

        return new AppConfig(answer, guess, true);
    }

    private static String requireValue(String[] args, int index, String flag) {
        if (index >= args.length) {
            throw new IllegalArgumentException("Флаг " + flag + " требует значения");
        }
        return args[index];
    }

    @Nullable
    public String getAnswer() {
        return answer;
    }

    @Nullable
    public String getGuess() {
        return guess;
    }

    public boolean isCheckMode() {
        return checkMode;
    }
}
