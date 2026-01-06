import java.util.*;

public class Leetcode_953 {

    public static void main(String[] args) {
        String[] words = {"hello", "leetcode"};
        String order = "hlabcdefgijkmnopqrstuvwxyz";

        Map<Character, Integer> orderMap = new HashMap<>();

    
        for (int i = 0; i < order.length(); i++) {
            orderMap.put(order.charAt(i), i);
        }

        
        for (int i = 0; i < words.length - 1; i++) {
            for (int j = 0; j < words[i].length(); j++) {

                
                if (j >= words[i + 1].length()) {
                    System.out.println(false);
                    return;
                }

                // Compare different characters
                if (words[i].charAt(j) != words[i + 1].charAt(j)) {
                    int currIndex = orderMap.get(words[i].charAt(j));
                    int nextIndex = orderMap.get(words[i + 1].charAt(j));

                    if (currIndex > nextIndex) {
                        System.out.println(false);
                        return;
                    } else {
                        break; 
                    }
                }
            }
        }

        
        System.out.println(true);
    }
}
