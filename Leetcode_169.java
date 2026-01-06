
import java.util.Map;

public class Leetcode_169 {
    public static void main(String[] args) {
        int nums[]={2,2,1,1,1,2,2};
        int max=nums.length/2;
        System.out.println(max);
        Map<Integer, Integer> countMap = new java.util.HashMap<>();
        for (int num : nums) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
            if (countMap.get(num) > max) {
                System.out.println("Majority element is: " + num);
                break;
            }
        }
        System.out.println(countMap);
    }
    
}
