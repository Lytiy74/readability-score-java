package readability.score;

import readability.Text;

public interface ReadablityScoreStrategy {
    double calculate(Text text);
    String getName();
    default int getAge(double score) {
        return GradeLevel.getByScore(score).getAge();
    }
}
