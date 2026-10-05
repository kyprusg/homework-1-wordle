package academy.fiveletters;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Точка входа в игру «5 букв». */
public final class Main {

    private static final Logger LOG = LoggerFactory.getLogger(Main.class);

    private Main() {
    }

    public static void main(String[] args) {
        LOG.debug("Аргументы запуска: {}", String.join(" ", args));

        AppConfig config = AppConfig.parse(args);

        if (config.isCheckMode()) {
            runCheckMode(config);
            return;
        }

        runInteractive(config);
    }

    // Одна попытка в детерминированном режиме
    private static void runCheckMode(AppConfig config) {
        Dictionary dictionary = new Dictionary();
        String answer = config.getAnswer();
        String guess = config.getGuess();
        if (answer == null || guess == null) {
            throw new IllegalStateException(
                "В режиме check обязательны --answer и --guess");
        }

        GameSession session = new GameSession(
            answer,
            AppConfig.DEFAULT_MAX_ATTEMPTS,
            Set.copyOf(dictionary.getWords()));

        GuessResult result = session.makeGuess(guess);
        System.out.println(GameRenderer.renderGuess(guess.toLowerCase(), result));
    }

    //Интерактивный режим
    private static void runInteractive(AppConfig config) {
        Dictionary dictionary = new Dictionary();
        BufferedReader in = new BufferedReader(
            new InputStreamReader(System.in, StandardCharsets.UTF_8));
        ConsoleApp app = new ConsoleApp(config, dictionary, in, System.out);
        app.run();
    }
}
