import java.util.*;

class Solution {

    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {

            // Convert string into character array
            char[] chars = s.toCharArray();

            // Sort characters
            Arrays.sort(chars);

            // Create sorted string as key
            String key = new String(chars);

            // Create list if key is not present
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Add original string
            map.get(key).add(s);
        }

        return new ArrayList<>(map.values());
    }
}