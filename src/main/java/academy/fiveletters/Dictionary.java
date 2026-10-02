package academy.fiveletters;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class Dictionary {

    private final List<String> words;

    public Dictionary(){
        InputStream is = getClass().getClassLoader().getResourceAsStream("dictionary.txt");

        if (is == null){
            throw new IllegalStateException("Файл dictionary.txt не найден в ресурсах!");
        }

        try(BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))){
            this.words = reader.lines()
                .map(String::trim)
                .filter(line -> !line.isEmpty() && !line.startsWith("#"))
                .collect(Collectors.toList());
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при чтении словаря",e);
        }

        if (words.size()<50){
            throw new IllegalArgumentException("Словарь должен содержать минимум 50 слов");
        }
        for(String word : words){
            if (word==null || word.length()!=5){
                throw new IllegalArgumentException("Все слова должны состоять из 5 букв! Найдено:"+word);
            }
        }
    }
    public String getRandomWord(long seed){
        Random random = new Random(seed);
        int index = random.nextInt(words.size());
        return words.get(index);
    }
    public Dictionary(List<String> words){
        if (words==null || words.isEmpty()){
            throw new IllegalArgumentException("Словарь не может быть пустым");
        }
        if (words.size()<50){
            throw new IllegalArgumentException("Словарь должен содержать минимум 50 слов");
        }
        for(String word : words){
            if (word==null || word.length()!=5){
                throw new IllegalArgumentException("Все слова должны состоять из 5 букв! Найдено:"+word);
            }
        }
        this.words =List.copyOf(words);
    }
    public String getRandomWord(int seed){
        Random random = new Random(seed);
        int index = random.nextInt(words.size());
        return words.get(index);
    }
    public List<String> getWords() {
        return words;
    }
}
