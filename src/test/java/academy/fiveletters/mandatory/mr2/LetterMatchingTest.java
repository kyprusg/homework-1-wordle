package academy.fiveletters.mandatory.mr2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import academy.fiveletters.Dictionary;
import academy.fiveletters.GameSession;
import academy.fiveletters.GuessResult;
import academy.fiveletters.LetterStatus;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

/** Обязательные тесты: раскраска букв. */
@DisplayName("MR2. Проверка букв")
class LetterMatchingTest {

    private static final long SEED_OZERO = 0L;
    private static final int MAX_ATTEMPTS = 6;

    @Test
    @DisplayName("Базовый случай: загадано \"озеро\", ввод \"арбуз\" -> ❌🟡❌❌🟡")
    void basicCase() {
        Dictionary dict = new Dictionary();
        GameSession session = new GameSession("озеро", MAX_ATTEMPTS, Set.copyOf(dict.getWords()));
        GuessResult result = session.makeGuess("арбуз");
        List<LetterStatus> s = result.getStatuses();
        assertEquals(LetterStatus.ABSENT, s.get(0));
        assertEquals(LetterStatus.PRESENT, s.get(1));
        assertEquals(LetterStatus.ABSENT, s.get(2));
        assertEquals(LetterStatus.ABSENT, s.get(3));
        assertEquals(LetterStatus.PRESENT, s.get(4));
}

    @Test
    @DisplayName("Полное совпадение: загадано \"озеро\", ввод \"озеро\" -> ✅✅✅✅✅")
    void exactMatch() {
        Dictionary dict = new Dictionary();
        GameSession session = new GameSession("озеро", LetterMatchingTest.MAX_ATTEMPTS, Set.copyOf(dict.getWords()));
        GuessResult result = session.makeGuess("озеро");

        assertTrue(result.isWin());
        for (LetterStatus status : result.getStatuses()){
            assertEquals(LetterStatus.CORRECT,status);
        }
    }

    @Test
    @DisplayName("Повторяющиеся буквы: загадано \"сорок\", ввод \"оооом\" -> ❌✅❌✅❌")
    void repeatedLettersAreNotDoubleCounted() {
        Dictionary dict = new Dictionary();
        GameSession session = new GameSession("сорок", LetterMatchingTest.MAX_ATTEMPTS, Set.copyOf(dict.getWords()));
        GuessResult result = session.makeGuess("оооом");
        List<LetterStatus> s = result.getStatuses();
        assertEquals(LetterStatus.ABSENT, s.get(0));
        assertEquals(LetterStatus.CORRECT, s.get(1));
        assertEquals(LetterStatus.ABSENT, s.get(2));
        assertEquals(LetterStatus.CORRECT, s.get(3));
        assertEquals(LetterStatus.ABSENT, s.get(4));
    }

    @Test
    @DisplayName("Ни одна буква не подошла: все позиции ❌")
    void noMatchingLetters() {
        Dictionary dict = new Dictionary();
        GameSession session = new GameSession("озеро", LetterMatchingTest.MAX_ATTEMPTS, Set.copyOf(dict.getWords()));
        GuessResult result = session.makeGuess("клинт");

        for (LetterStatus status : result.getStatuses()) {
            assertEquals(LetterStatus.ABSENT, status);
        }
    }
}
