package academy.fiveletters;

import org.jspecify.annotations.Nullable;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;

/**
 * Интерактивное консольное приложение: меню и запуск партий.
 *
 * Меню:
 * 1 — новая игра
 * 2 — выход
 *
 * После окончания партии управление возвращается в меню — можно играть
 * сколько угодно раз без перезапуска программы.
 */
public final class ConsoleApp {

    private static final String MENU_ITEM_NEW_GAME = "1";
    private static final String MENU_ITEM_EXIT = "2";

    private static final String MENU_PROMPT = "1 — новая игра, 2 — выход";
    private static final String INPUT_PROMPT = "> ";
    private static final String EXIT_MESSAGE = "Выход.";
    private static final String INVALID_MENU_PREFIX = "Неверный пункт меню: ";

    private final Dictionary dictionary;
    private final BufferedReader in;
    private final PrintStream out;

    public ConsoleApp(
        AppConfig config,
        Dictionary dictionary,
        BufferedReader in,
        PrintStream out) {
        this.dictionary = dictionary;
        this.in = in;
        this.out = out;
    }

    //запускаем главный цикл меню
    public void run() {
        while (true) {
            out.println(MENU_PROMPT);
            out.print(INPUT_PROMPT);
            out.flush();

            String choice = readLine();
            if (choice == null) {
                break;
            }
            choice = choice.trim();

            if (MENU_ITEM_EXIT.equals(choice)) {
                out.println(EXIT_MESSAGE);
                return;
            }
            if (MENU_ITEM_NEW_GAME.equals(choice)) {
                startNewGame();
            } else {
                out.println(INVALID_MENU_PREFIX + choice);
            }
        }
    }

    private void startNewGame() {
        GameSession session = new GameSession(
            dictionary.getRandomWord(System.nanoTime()),
            AppConfig.DEFAULT_MAX_ATTEMPTS,
            java.util.Set.copyOf(dictionary.getWords()));
        GameRunner runner = new GameRunner(session, in, out);
        runner.run();
    }

    @Nullable
    private String readLine() {
        try {
            return in.readLine();
        } catch (IOException e) {
            return null;
        }
    }
}
