import java.util.*;

public class Q1b {

    private static Map<Integer, List<String>> cache = new HashMap<>();

    public static List<String> wordBreak(String userQuery, List<String> marketingDict) {
        cache.clear();
        Set<String> keywords = new HashSet<>(marketingDict);
        return findSegments(userQuery, keywords, 0);
    }

    static List<String> findSegments(String query, Set<String> keywords, int index) {
        if (cache.containsKey(index)) return cache.get(index);

        List<String> segments = new ArrayList<>();

        if (index == query.length()) {
            segments.add("");
            return segments;
        }

        for (int pointer = index + 1; pointer <= query.length(); pointer++) {
            String token = query.substring(index, pointer);

            if (keywords.contains(token)) {
                List<String> remainingParts = findSegments(query, keywords, pointer);

                for (String part : remainingParts) {
                    if (part.isEmpty()) {
                        segments.add(token);
                    } else {
                        segments.add(token + " " + part);
                    }
                }
            }
        }

        cache.put(index, segments);
        return segments;
    }

    public static void main(String[] args) {
        System.out.println(wordBreak("nepaltrekkingguide",
            Arrays.asList("nepal", "trekking", "guide", "nepaltrekking")));

        System.out.println(wordBreak("visitkathmandunepal",
            Arrays.asList("visit", "kathmandu", "nepal", "visitkathmandu", "kathmandunepal")));

        System.out.println(wordBreak("everesthikingtrail",
            Arrays.asList("everest", "hiking", "trek")));
    }
}