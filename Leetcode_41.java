

public class Leetcode_41 {
     public static void main(String[] args) {
        int nums[] = {3, 4, -1, 1};
        int n=nums.length;
        int contains=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i] == 1) {
                contains=1;
                break;
            }
        }
        if(contains==0){
            System.out.println(1);
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(nums[i]<=0 || nums[i]>nums.length){
                nums[i]=1;
            }
        }
        for(int i=0;i<nums.length;i++){
            int a=Math.abs(nums[i]);
            
            if(a==n){
                nums[0]=-Math.abs(nums[0]);
            }
            else{
                nums[a]=-Math.abs(nums[a]);
            }
        }

        for(int i=1;i<nums.length;i++){
            if(nums[i]>0){
                System.out.println(i);
                return;
            }
        }
        if(nums[0]>0){
            System.out.println(n);
        }
        else{
            System.out.println(n+1);
        }

        

         
     }
    
}
