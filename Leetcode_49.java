import java.util.*;

public class Leetcode_49 {

    // Function to group anagrams
    public static List<List<String>> groupAnagrams(String[] strs) {

        // If input is empty, return empty list
        if (strs.length == 0) {
            return new ArrayList<>();
        }

        // Map to store sorted string as key and list of anagrams as value
        Map<String, List<String>> map = new HashMap<>();

        // Loop through each word
        for (String s : strs) {

            // Convert string to char array
            char[] ch = s.toCharArray();
            // Sort the characters
            Arrays.sort(ch);
            // Convert sorted char array to string (key)
            String key = new String(ch);
            // If key not present, create new list
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            // Add original string to the list
            map.get(key).add(s);
        }

        // Return grouped anagrams
        return new ArrayList<>(map.values());
    }

    // Main function
    public static void main(String[] args) {

        // Input array
        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        // Call function
        List<List<String>> result = groupAnagrams(strs);

        // Print output
        System.out.println(result);
    }
}
