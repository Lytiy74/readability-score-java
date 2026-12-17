package readability;

import java.util.Arrays;

public class Text {
    private final String content;
    private final int sentencesCount;
    private final int wordsCount;
    private final int charactersCount;
    private final int syllablesCount;

    private int polysyllablesCount;

    public Text(String text) {
        this.content = text;
        String[] sentences = text.split("[.!?]+\\s*");
        sentencesCount = sentences.length;
        String[] words = getWords(text);
        wordsCount = words.length;
        char[] characters = text.replaceAll("\\s", "").toCharArray();
        charactersCount = characters.length;
        syllablesCount = countSyllables(words);
    }

    public static String[] getWords(String text) {
        return text.trim().split("\\s+");
    }

    public int getPolysyllablesCount() {
        return polysyllablesCount;
    }

    public String getContent() {
        return content;
    }

    public int getSyllablesCount() {
        return syllablesCount;
    }

    public int getSentencesCount() {
        return sentencesCount;
    }

    public int getWordsCount() {
        return wordsCount;
    }

    public int getCharactersCount() {
        return charactersCount;
    }

    private int countSyllables(String[] words) {
        return Arrays.stream(words)
                .mapToInt(this::countSyllables)
                .sum();
    }

    public int countSyllables(String word) {
        word = word.toLowerCase().replaceAll("[^a-z]", "");
        final String vowels = "aeiouy";
        int syllables = 0;
        boolean lastLetterIsVowel = false;
        int length = word.length();

        if (word.endsWith("e")) {
            length -= 1;
        }

        for (int i = 0; i < length; i++) {
            boolean isVowel = vowels.indexOf(word.charAt(i)) != -1;
            if (isVowel && !lastLetterIsVowel) syllables++;
            lastLetterIsVowel = isVowel;
        }

        if (syllables > 2) polysyllablesCount++;
        return syllables == 0 ? 1 : syllables;
    }
}
