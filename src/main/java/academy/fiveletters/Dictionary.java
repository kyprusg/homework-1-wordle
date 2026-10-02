package academy.fiveletters;

import java.util.List;

public class Dictionary {

    private final List<String> words;

    public Dictionary(List<String> words){
        if (words==null || words.isEmpty()){
            throw new IllegalArgumentException("Словарь не может быть пустым");
        }
        if (words.size()<50){
            throw new IllegalArgumentException("Словарь должен содержать максимум 50 слов");
        }
        for(String word : words){
            if (word==null || word.length()!=5){
                throw new IllegalArgumentException("Все слова должны состоять из 5 букв! Найдено:"+word);
            }
        }
        this.words =List.copyOf(words);
    }

}
