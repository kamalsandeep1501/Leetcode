public class Clock_Wise_Rotation {

    public  static  void rotate(int [] arr,int star,int end){
        while(star<end){
            int temp=arr[star];
            arr[star]=arr[end];
            arr[end]=temp;
            star++;
            end--;
        }
    }
    public static void main(String[] args) {
        int arr[] = {10,20,15,2,23,90,67};
        int k=1;
        int n=arr.length;
         k=k%n;
        // int temp[]=new int[n];
        // for(int i=0;i<n;i++){
        //     temp[(i+k)%n]=arr[i];
        // }
        // for(int i=0;i<n;i++){
        //     System.out.print(temp[i] +" ");
        // }
        rotate(arr, 0, n-1);
        rotate(arr, 0, k-1);
        rotate(arr, k, n-1);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i] +" ");
        } 
    }
}
