package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import academy.fiveletters.Dictionary;
import academy.fiveletters.GameSession;
import academy.fiveletters.GameStatus;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Set;

/** Обязательные тесты: завершение партии. */
@DisplayName("MR2. Победа и поражение")
class GameOutcomeTest {

    private static final int MAX_ATTEMPTS = 6;
    private GameSession newSession() {
        Dictionary dict = new Dictionary();
        return new GameSession("озеро", MAX_ATTEMPTS, Set.copyOf(dict.getWords()));
    }
    @Test
    @DisplayName("Угаданное слово переводит сессию в статус WIN")
    void correctGuessWinsTheGame() {
        GameSession session = newSession();
        session.makeGuess("озеро");
        assertEquals(GameStatus.WIN, session.getStatus());
    }

    @Test
    @DisplayName("После 6 неудачных попыток сессия переходит в статус LOSE")
    void sixFailedAttemptsLoseTheGame() {
        GameSession session = newSession();
        String[] misses = {"арбуз", "берег", "ветер", "город", "домик", "зебра"};
        for (String miss : misses) {
            session.makeGuess(miss);
        }
        assertEquals(GameStatus.LOSE, session.getStatus());
    }

    @Test
    @DisplayName("При поражении показывается загаданное слово")
    void answerIsRevealedOnLoss() {
        GameSession session = newSession();
        String[] misses = {"арбуз", "берег", "ветер", "город", "домик", "зебра"};
        for (String miss : misses) {
            session.makeGuess(miss);
        }
        assertEquals(GameStatus.LOSE, session.getStatus());
        assertEquals("озеро", session.getAnswer());
    }

    @Test
    @DisplayName("Завершённая партия больше не принимает попытки")
    void finishedGameRejectsFurtherGuesses() {
        GameSession session = newSession();
        session.makeGuess("озеро");
        assertEquals(GameStatus.WIN, session.getStatus());
        assertThrows(IllegalStateException.class, () -> session.makeGuess("арбуз"));
    }
}
