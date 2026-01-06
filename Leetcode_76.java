
import java.util.*;

public class Leetcode_76 {
    public static void main(String[] args) {
        String s="ADOBECODEBANC";
        String t="ABC";

        Map<Character,Integer> mapt = new HashMap<>();
        for(char c:t.toCharArray()){
            mapt.put(c,mapt.getOrDefault(c,0)+1);
        }
        int required = mapt.size();
        int left=0;
        int right=0;
        int create =0;
        Map<Character,Integer> SubMap = new HashMap<>();
        int ans [] = {-1,0,0}; //length , left , right
        while(right<s.length()){
            char c = s.charAt(right);
            SubMap.put(c,SubMap.getOrDefault(c,0)+1);

            if(mapt.containsKey(c) && SubMap.get(c).intValue() == mapt.get(c).intValue()){
                create++;
            }
            while(left<=right && create==required){
                char ch = s.charAt(left);
                if(ans[0]==-1 || right - left + 1 < ans[0]){
                    ans[0] = right - left + 1;
                    ans[1] = left;
                    ans[2] = right;
                }
                SubMap.put(ch,SubMap.get(ch)-1);
                if(mapt.containsKey(ch) && SubMap.get(ch).intValue() < mapt.get(ch).intValue()){
                    create--;
                }
                left++;
            }
            right++;


            

            
        }
        if(ans[0]==-1){
            System.out.println("");
        }else{
            System.out.println(s.substring(ans[1],ans[2]+1));
        }


    }
    
}
