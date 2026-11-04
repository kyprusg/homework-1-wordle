package academy.fiveletters.mandatory.mr1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import academy.fiveletters.Dictionary;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Обязательные тесты: словарь. */
@DisplayName("MR1. Словарь")
class DictionaryTest {

    private List<String> createValidWords() {
        List<String> words = new ArrayList<>();
        String[] base = {
            "озеро", "арбуз", "берег", "ветер", "город",
            "домик", "зебра", "жалко", "зимой", "игрок",
            "каюта", "лесок", "моряк", "норка", "обувь",
            "песок", "рояль", "сахар", "трава", "уголь",
            "фрукт", "холст", "цветы", "чашка", "шумок",
            "щепка", "экран", "южный", "якорь", "ягода",
            "банан", "вишня", "груша", "дупло", "ежиха",
            "жизнь", "завод", "икона", "кубик", "лампа",
            "мышка", "нитки", "океан", "пятно", "робот",
            "сумка", "тайга", "улица", "филин", "хомяк"
        };
        for (String s : base) {
            words.add(s);
        }
        return words;
    }

    @Test
    @DisplayName("Словарь содержит не меньше 50 слов")
    void dictionaryContainsAtLeastFiftyWords() {
        Dictionary realDictionary = new Dictionary();
        assertTrue(
                realDictionary.getWords().size() >= 50,
                "В реальном словаре должно быть минимум 50 слов, а найдено: "
                        + realDictionary.getWords().size());
    }

    @Test
    @DisplayName("Невозможно создать словарь с менее чем 50 словами")
    void dictionaryWithLessThanFiftyWordsIsRejected() {
        List<String> tooFew = createValidWords().subList(0, 49);
        assertThrows(IllegalArgumentException.class, () -> new Dictionary(tooFew));
    }

    @Test
    @DisplayName("Все слова словаря состоят ровно из 5 букв")
    void allWordsAreExactlyFiveLettersLong() {
        // 1. Проверяем реальный словарь
        Dictionary realDictionary = new Dictionary();
        for (String word : realDictionary.getWords()) {
            assertEquals(5, word.length(), "Слово '" + word + "' должно состоять из 5 букв");
        }

        List<String> words = createValidWords();
        words.set(0, "кот");
        assertThrows(IllegalArgumentException.class, () -> new Dictionary(words));
    }

    @Test
    @DisplayName("Пустой словарь приводит к ошибке, а не к запуску игры без слова")
    void emptyDictionaryIsRejected() {
        List<String> empty = new ArrayList<>();
        assertThrows(IllegalArgumentException.class, () -> new Dictionary(empty));
    }
}
