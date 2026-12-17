package readability.score;

import readability.Text;

public class Ari implements ReadablityScoreStrategy {
    @Override
    public double calculate(Text text) {
        return calculate(text.getSentencesCount(), text.getWordsCount(), text.getCharactersCount());
    }

    public static double calculate(double sentences, double words, double characters) {
        return 4.71 * (characters / words) + 0.5 * (words / sentences) - 21.43;
    }

    @Override
    public String getName() {
        return "Automated Readability Index";
    }
}
