import java.util.*;
public class Sum_of_target {
    public static void main(String[] args) {
        Map<Integer, Integer> map = new HashMap<>();
        int[] nums = {1,7,3,2};

        int target=7;

        for(int i=0;i<nums.length;i++){
            
            int complement=target-nums[i];
            if(map.containsKey(complement)){
                System.out.println("Pair found: (" + nums[i] + ", " + complement + ")");
            }
            map.put(nums[i],i);
        }
        System.out.print(map);

    }
    
}
