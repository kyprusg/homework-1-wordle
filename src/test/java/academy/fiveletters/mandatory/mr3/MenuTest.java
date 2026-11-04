package academy.fiveletters.mandatory.mr3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.LetterStatus;
import academy.fiveletters.support.CliRunner;
import academy.fiveletters.support.CliRunner.Result;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: меню и режим автопроверки. */
@DisplayName("MR3. Меню и детерминированный режим")
class MenuTest {

    @Test
    @DisplayName("Некорректный пункт меню не роняет программу")
    void invalidMenuChoiceDoesNotCrash() {
        Result result = CliRunner.runWithInput("abc\n2\n");

        assertEquals(0, result.exitCode(), "Программа должна завершиться с кодом 0. stderr: " + result.stderr());
        assertTrue(
                result.stdout().toLowerCase().contains("неверн"),
                "В выводе должно быть сообщение о некорректном пункте меню. stdout: " + result.stdout());
    }

    @Test
    @DisplayName("Можно сыграть несколько партий подряд без перезапуска")
    void severalGamesInARow() {
        String input = "1\nарбуз\n1\nозеро\n2\n";
        Result result = CliRunner.runWithInput(input);

        assertEquals(0, result.exitCode(), "Программа должна завершиться с кодом 0. stderr: " + result.stderr());

        long menuCount = result.stdout()
                .lines()
                .filter(line -> line.contains("новая игра"))
                .count();
        assertTrue(menuCount >= 2, "Меню должно показаться минимум дважды. stdout: " + result.stdout());
    }

    @Test
    @DisplayName("Детерминированный режим даёт предсказуемый вывод для автопроверки")
    void deterministicModeProducesPredictableOutput() {
        Result result = CliRunner.run("check", "--answer", "озеро", "--guess", "арбуз");

        assertEquals(0, result.exitCode(), "Check-режим должен завершиться успешно. stderr: " + result.stderr());
        assertTrue(
                result.stdout().contains("арбуз"), "В выводе должно быть введённое слово. stdout: " + result.stdout());
        assertTrue(
                result.stdout().contains(LetterStatus.ABSENT.getSymbol())
                        || result.stdout().contains(LetterStatus.CORRECT.getSymbol())
                        || result.stdout().contains(LetterStatus.PRESENT.getSymbol()),
                "В выводе должны быть символы раскраски. stdout: " + result.stdout());
    }
}
