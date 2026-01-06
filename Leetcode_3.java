import java.util.*;
public class Leetcode_3 {

    public static void main(String[] args) {
        String s = "abcabcbb";
        int n = s.length();
        int ans = 0;

        int left=0;
        int right=0;
        Set<Character> set = new HashSet<>();

        while(right<n){
            char c = s.charAt(right);
            
            while(set.contains(c)){
                set.remove(s.charAt(left));
                left+=1;
            }
            set.add(c);
            ans = Math.max(ans, right - left + 1);
            right+=1;
        }
        
    }
    
}
