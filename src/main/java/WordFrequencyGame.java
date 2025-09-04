import java.util.*;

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
        for (Map.Entry<String, Integer> entry : countFrequencies.entrySet()) {
            String s = entry.getKey() + " " + entry.getValue();
            joiner.add(s);
        }
        return joiner;
    }

    private Map<String, Integer> countFrequencies(String[] words) {
        Map<String, Integer> groups = new LinkedHashMap<>();
        for (int i = 0; i < words.length; i++) {
            if (!groups.containsKey(words[i])) {
                groups.put(words[i], 1);
            } else {
                groups.put(words[i], groups.get(words[i]) + 1);
            }
        }
        return groups;
    }

    private static Map<String, List<String>> groupSameWords(String[] words) {
        List<String> inputList = new ArrayList<>();
        for (String s : words) {
            inputList.add(s);
        }

        //get the map for the next step of sizing the same word
        Map<String, List<String>> map = new HashMap<>();
        for (String input1 : inputList) {
            if (!map.containsKey(input1)) {
                ArrayList arr = new ArrayList<>();
                arr.add(input1);
                map.put(input1, arr);
            } else {
                map.get(input1).add(input1);
            }
        }
        return map;
    }
}
