import java.util.Arrays;

public class Leetcode_179 {
    public static void main(String[] args) {
        int[] nums = {3, 30, 34, 5, 9};
        String[] strNums = new String[nums.length];
        for(int i = 0; i < nums.length; i++){
            strNums[i] = String.valueOf(nums[i]);
        }
        Arrays.sort(strNums, (a, b) -> (b + a).compareTo(a + b));
        System.out.println(String.join("", strNums));
        
    }
    
}
