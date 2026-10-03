package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import academy.fiveletters.Dictionary;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: одинаковый seed обязан давать одинаковое загаданное слово. */
@DisplayName("MR1. Воспроизводимость по seed")
class SeedTest {

    @Test
    @DisplayName("Одинаковый seed даёт одинаковое загаданное слово")
    void sameSeedProducesSameAnswer() {
        Dictionary dictionary = new Dictionary();
        long seed = 42L;

        String word1 = dictionary.getRandomWord(seed);
        String word2 = dictionary.getRandomWord(seed);
        String word3 = dictionary.getRandomWord(seed);

        assertEquals(word1, word2,
            "Два вызова с одним seed должны вернуть одно слово");
        assertEquals(word2, word3,
            "Три вызова с одним seed должны вернуть одно слово");
    }

    @Test
    @DisplayName("Разные seed'ы дают разные слова хотя бы иногда")
    void differentSeedsProduceDifferentAnswers() {
        Dictionary dictionary = new Dictionary();
        String first = dictionary.getRandomWord(1L);

        boolean foundDifferent = false;
        for (long seed = 2; seed <50; seed++){
            if (!dictionary.getRandomWord(seed).equals(first)){
                foundDifferent = true;
                break;
            }
        }
        assertTrue(foundDifferent,
            "Разные seed'ы должны давать хотя бы иногда разные слова");
    }
}
