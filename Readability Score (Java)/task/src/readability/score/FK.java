package readability.score;

import readability.Text;

public class FK implements ReadablityScoreStrategy {

    @Override
    public double calculate(Text text) {
        return (0.39 * ((double) text.getWordsCount() / text.getSentencesCount()))
                +
                (11.8 * ((double) text.getSyllablesCount() / text.getWordsCount())) - 15.59;
    }

    @Override
    public String getName() {
        return "Flesch-Kincaid readability tests";
    }
}
