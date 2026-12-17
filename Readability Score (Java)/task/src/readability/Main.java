package readability;

import readability.score.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Main {
    private static final String REPORT_TEMPLATE = """
            Words: %d
            Sentences: %d
            Characters: %d
            Syllables: %d
            Polysyllables: %d
            """;

    private static final Map<String, ReadablityScoreStrategy> readabilityStrategies = new LinkedHashMap<>();

    static {
        readabilityStrategies.put("ARI", new Ari());
        readabilityStrategies.put("FK", new FK());
        readabilityStrategies.put("SMOG", new Smog());
        readabilityStrategies.put("CL", new ColemanLiau());
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            String input = readTextFromFile(args[0]);

            Text text = new Text(input);
            System.out.println("The text is:\n" + text.getContent() + "\n");

            System.out.printf(
                    Locale.US,
                    REPORT_TEMPLATE,
                    text.getWordsCount(),
                    text.getSentencesCount(),
                    text.getCharactersCount(),
                    text.getSyllablesCount(),
                    text.getPolysyllablesCount()
            );

            System.out.print("Enter the score you want to calculate (ARI, FK, SMOG, CL, all):\n");

            String choice = scanner.next();
            Collection<ReadablityScoreStrategy> strategies = switch (choice) {
                case "ARI" -> List.of(readabilityStrategies.get("ARI"));
                case "FK" -> List.of(readabilityStrategies.get("FK"));
                case "SMOG" -> List.of(readabilityStrategies.get("SMOG"));
                case "CL" -> List.of(readabilityStrategies.get("CL"));
                case "all" -> readabilityStrategies.values();
                default -> throw new IllegalStateException("Unexpected value: " + choice);
            };

            double avgAge = 0.0;
            for (ReadablityScoreStrategy strategy : strategies) {
                double score = strategy.calculate(text);
                int age = strategy.getAge(score);
                System.out.printf("%s: %.2f (about %d-year-olds).\n", strategy.getName(), score, age);
                avgAge = avgAge + age;
            }
            avgAge = avgAge / (double) strategies.size();

            System.out.printf("\nThis text should be understood in average by %.2f-year-olds.", avgAge);

        } catch (IOException e) {
            System.out.println("Error reading file");
            e.printStackTrace();
        }
    }

    private static String readTextFromFile(String fileName) throws IOException {
        Path path = Paths.get(fileName);
        return Files.readString(path, StandardCharsets.UTF_8);
    }
}

