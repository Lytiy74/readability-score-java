package readability.score;

public enum GradeLevel {
    KINDERGARTEN(6, 1),
    FIRST_GRADE(7, 2),
    SECOND_GRADE(8, 3),
    THIRD_GRADE(9, 4),
    FOURTH_GRADE(10, 5),
    FIFTH_GRADE(11, 6),
    SIXTH_GRADE(12, 7),
    SEVENTH_GRADE(13, 8),
    EIGHTH_GRADE(14, 9),
    NINTH_GRADE(15, 10),
    TENTH_GRADE(16, 11),
    ELEVENTH_GRADE(17, 12),
    TWELFTH_GRADE(18, 13),
    COLLEGE_STUDENT(22, 14);

    private final int score;
    private final int age;

    GradeLevel(int age, int score) {
        this.age = age;
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public int getAge() {
        return age;
    }

    public static GradeLevel getByScore(double score) {
        return getByScore((int) Math.ceil(score));
    }
    public static GradeLevel getByScore(int score) {
        int clamped = Math.max(1, Math.min(score, values().length));
        return values()[clamped - 1];
    }

}