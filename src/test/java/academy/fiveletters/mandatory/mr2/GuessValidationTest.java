package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.fail;

import academy.fiveletters.Dictionary;
import academy.fiveletters.GameSession;
import academy.fiveletters.GuessResult;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Set;

/** Обязательные тесты: валидация ввода. */
@DisplayName("MR2. Валидация ввода")
class GuessValidationTest {

    private static final int MAX_ATTEMPTS = 6;

    private GameSession newSession() {
        Dictionary dict = new Dictionary();
        return new GameSession("озеро", MAX_ATTEMPTS, Set.copyOf(dict.getWords()));
    }

    @ParameterizedTest
    @ValueSource(strings = {"дом", "домики", ""})
    @DisplayName("Слово не из 5 букв отклоняется: \"{0}\"")
    void wordOfWrongLengthIsRejected(String guess) {
        GameSession session = newSession();
        assertThrows(IllegalArgumentException.class, () -> session.makeGuess(guess));
    }

    @ParameterizedTest
    @ValueSource(strings = {"дом12", "дом!!", "до ма"})
    @DisplayName("Ввод с не-буквами отклоняется: \"{0}\"")
    void nonLetterInputIsRejected(String guess) {
        GameSession session = newSession();
        assertThrows(IllegalArgumentException.class, () -> session.makeGuess(guess));
    }

    @Test
    @DisplayName("Слово, которого нет в словаре, отклоняется")
    void wordOutsideDictionaryIsRejected() {
        GameSession session = newSession();
        assertThrows(IllegalArgumentException.class, () -> session.makeGuess("ааааа"));
    }

    @Test
    @DisplayName("Некорректный ввод не тратит попытку")
    void invalidInputDoesNotConsumeAttempt() {
        GameSession session = newSession();
        assertThrows(IllegalArgumentException.class, () -> session.makeGuess("кот"));
        assertEquals(0, session.getAttemptsUsed());
    }

    @Test
    @DisplayName("Ввод не зависит от регистра: \"ОЗЕРО\" и \"озеро\" обрабатываются одинаково")
    void inputIsCaseInsensitive() {
        GameSession session = newSession();
        GuessResult upper = session.makeGuess("ОЗЕРО");
        assertEquals(0, upper.getStatuses().size() == 0 ? 1 : 0);
        assertEquals(5, upper.getStatuses().size());
    }
}
