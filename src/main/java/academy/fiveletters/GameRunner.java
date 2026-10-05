package academy.fiveletters;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Objects;

import org.jspecify.annotations.Nullable;

public final class GameRunner {

    private final GameSession session;
    private final BufferedReader in;
    private final PrintStream out;

    public GameRunner(GameSession session, BufferedReader in, PrintStream out) {
        this.session = session;
        this.in = in;
        this.out = out;
    }

    //Запуск партии и return: lose or win or in progress
    public GameStatus run() {
        while (session.getStatus() == GameStatus.IN_PROGRESS) {
            String line = readLine();
            if (line == null) {
                break;
            }
            handleGuess(line);
        }
        printOutcome();
        return session.getStatus();
    }

    private void handleGuess(String line) {
        try {
            GuessResult result = session.makeGuess(line);
            String normalized = line.toLowerCase();
            out.println(GameRenderer.renderGuess(normalized, result));

            if (session.getStatus() == GameStatus.IN_PROGRESS) {
                int left = session.getMaxAttempts() - session.getAttemptsUsed();
                out.println(GameRenderer.renderAttemptsLeft(left));
            }
        } catch (IllegalArgumentException | IllegalStateException e) {
            out.println(GameRenderer.renderError(
                Objects.requireNonNullElse(e.getMessage(), "неизвестная ошибка")));
        }
    }

    //финальное сообщение
    private void printOutcome() {
        GameStatus status = session.getStatus();
        if (status == GameStatus.WIN) {
            out.println(GameRenderer.renderWin(session.getAttemptsUsed()));
        } else if (status == GameStatus.LOSE) {
            out.println(GameRenderer.renderLoss(session.getAnswer()));
        }
    }

    //безопасно читаем
    @Nullable
    private String readLine() {
        try {
            return in.readLine();
        } catch (IOException e) {
            return null;
        }
    }
}
