public class Peak_In_Array {
    public static void main(String[] args) {
        int [] arr = {10,20,15,2,23,90,67};
        for(int i=0;i<arr.length;i++){
            int left=i-1;
            int right=i+1;
            if(left>=0 && right<arr.length && arr[i]>arr[left] && arr[i]>arr[right])
                    System.out.println(arr[i]);
                
            }
        }
}
    

