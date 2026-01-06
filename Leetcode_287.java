public class Leetcode_287 {
    public static void main(String[] args) {
        int[] nums = {3,1,3,4,2};
         int slow = nums[0];
        int fast = nums[slow];

        while(slow!=fast){
            slow=nums[slow];
            fast=nums[nums[fast]];
        }
        slow =0;
        while(slow!=fast){
            slow=nums[slow];
            fast=nums[fast];
        }
        System.out.println(slow);
    }
    
}
