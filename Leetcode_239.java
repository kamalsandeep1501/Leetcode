import java.util.*;
public class Leetcode_239 {
    public static void main(String[] args) {
        int [] nums = {1,3,-1,-3,5,3,6,7};
        int k = 3;

        int n=nums.length;
        int [] ans = new int[n - k + 1];
        Deque<Integer> deque = new LinkedList<>();

        for(int i=0;i<nums.length;i++){
            while(!deque.isEmpty() && deque.peekFirst() < i - k + 1){
                deque.pollFirst();
            }

            while(!deque.isEmpty() && nums[deque.peekLast()] < nums[i]){
                deque.pollLast();
            }

            deque.offerLast(i);

            if(i >= k - 1){
                ans[i - k + 1] = nums[deque.peekFirst()];
            }

        }

    }
    
}
