package readability.score;

import readability.Text;

public class ColemanLiau implements  ReadablityScoreStrategy {
    @Override
    public double calculate(Text text) {
        double l = ((double) text.getCharactersCount() / text.getWordsCount()) * 100.0;
        double s = ((double) text.getSentencesCount() / text.getWordsCount()) * 100.0;
        return 0.0588 * l - 0.296 * s - 15.8;
    }

    @Override
    public String getName() {
        return "Coleman-Liau index";
    }
}
