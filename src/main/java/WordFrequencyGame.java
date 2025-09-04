import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordFrequencyGame {

    public static final String ANY_SPACE = "\\s+";

    public String getResult(String inputStr) {
        String[] words = inputStr.split(ANY_SPACE);
        if (words.length == 1) {
            return inputStr + " 1";
        } else {
            try {
                Map<String, Integer> countFrequencies = countFrequencies(words);
                StringJoiner joiner = composeOutput(countFrequencies);
                return joiner.toString();
            } catch (Exception e) {
                return "Calculate Error";
            }
        }
    }

    private static StringJoiner composeOutput(Map<String, Integer> countFrequencies) {
        countFrequencies = countFrequencies.entrySet()
                .stream()
                .sorted((e1, e2) -> e2.getValue().compareTo(e1.getValue()))
                .collect(LinkedHashMap::new, (m, e) -> m.put(e.getKey(), e.getValue()), Map::putAll);
        StringJoiner joiner = new StringJoiner("\n");
        countFrequencies.forEach((key, value) -> joiner.add(key + " " + value));
        return joiner;
    }

    private Map<String, Integer> countFrequencies(String[] words) {
        return Arrays.stream(words)
                .collect(Collectors.toMap(
                        Function.identity(),
                        word -> 1,
                        Integer::sum
                ));
    }
}