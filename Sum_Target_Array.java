public class Sum_Target_Array {
    public static void main(String[] args){
        
        // Tim sort - Hybrid sorting algorithm derived from merge sort and insertion sort O n log n -- Arrays.sort()

        int arr [] ={1,5,7,-1,5};
        int target=6;
        int count=0;
            for (int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j]==target){
                    count++;
                    System.out.println("Pair found  " + arr[i] + ", " + arr[j]);
                }
            }
        }
        System.out.println("Total Pairs: " + count);

        // for(int i=0;i<arr.length;i++){
        //     System.err.println(target - arr[i]);
        // }

        // HashSet<Integer> s=new HashSet<>();
        // for(int i=0;i<arr.length;i++){
        //     int temp=target - arr[i];
        //     System.out.println(" temp  " + temp);
        //     if(s.contains(temp)){
        //         count++;
        //         //System.out.println("Pair found  " + arr[i] + ", " + temp);
        //     }
        //     s.add(arr[i]);
        // }

        // Arrays.sort(arr);
        // int left=0;
        // int right=arr.length -1;

        // while(left<right){
        //     int sum=arr[left] + arr[right];

        //     if(sum==target){
        //          System.out.println("Pair found  " + arr[left] + ", " + arr[right]);
        //         count++;
        //         left++;
        //         right--;
               
        //     }
        //     else if(sum<target){
        //         left++;
        //     }
        //     else{
        //         right--;
        //     }
            
        // }
        // System.out.println("Total Pairs: " + count);


    }
    
}
