public class Leetcode_31 {
    static void swap(int [] arr,int i ,int j){
        int temp = arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
    }
    static void reverse(int [] arr,int start){
        int end = arr.length -1;
        while(start<end){
            swap(arr,start,end);
            start++;
            end--;
        }   
    }
    public static void main(String[] args) {
        int [] nums = {1,2,3};
        int i=nums.length-2;
        while(i>=0 && nums[i]>=nums[i+1]){
            i--;
        }
        if(i>=0){
            int j=nums.length-1;
            while(nums[j]<=nums[i]){
                j--;
            }
            swap(nums,i,j);
        }
        reverse(nums,i+1);

        for(int num:nums){
            System.out.print(num+" ");
        }

    }
}
