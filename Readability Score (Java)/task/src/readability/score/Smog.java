package readability.score;

import readability.Text;

public class Smog implements  ReadablityScoreStrategy {

    @Override
    public double calculate(Text text) {
        return 1.043 * Math.sqrt(text.getPolysyllablesCount() * ((double) 30 / text.getSentencesCount())) + 3.1291;
    }

    @Override
    public String getName() {
        return "Simple Measure of Gobbledygook";
    }
}

