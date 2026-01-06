
import java.util.*;

public class Leetcode_128 {
    public static void main(String[] args) {
        
        int arr[] = {100, 4, 200, 1, 3, 2};

        Set<Integer> num_set = new HashSet<>();
        for (int num : arr) {
            num_set.add(num);
        }
        int longestSub=1;
        for(int num:num_set){
            if(num_set.contains(num-1)){
                continue;
        }
        else{
            int count =1;
            int currentNum=num;
            while(num_set.contains(currentNum+1)){
                currentNum+=1;
                count+=1;
            }

            longestSub=Math.max(longestSub,count);
            
        }

    }
    System.out.println(longestSub);
    
}
}