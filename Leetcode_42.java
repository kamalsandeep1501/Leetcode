public class Leetcode_42 {
    public static void main(String[] args) {


        int[] height = {0,1,0,2,1,0,1,3,2,1,2,1};

        // int leftmax [] = new int[height.length];
        // int rightmax [] = new int[height.length];
        // leftmax[0] = height[0];
        // rightmax[height.length-1] = height[height.length-1];
        // for(int i=1;i<height.length;i++){
        //     leftmax[i] = Math.max(leftmax[i-1],height[i]);
        // }

        // for(int i=height.length-2;i>=0;i--){
        //     rightmax[i] = Math.max(rightmax[i+1],height[i]);
        // }
        // int water =0;
        // for(int i=0;i<height.length;i++){
        //     water += Math.min(leftmax[i],rightmax[i]) - height[i];
        // }
        // System.out.println(water);

        int left=0;
        int right=height.length-1;
        int leftmax=0;
        int rightmax=0;

        int water=0;

        while(left<right){
            if(height[left]<height[right]){
                leftmax = Math.max(leftmax,height[left]);
                if(leftmax-height[left]>0){
                    water += leftmax - height[left];
                }   
                left++;
            }
            else{
                rightmax = Math.max(rightmax,height[right]);
                if(rightmax-height[right]>0){
                    water += rightmax - height[right];
                }   
                right--;
            }
        }


        
    }
}
