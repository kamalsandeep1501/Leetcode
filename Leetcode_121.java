public class Leetcode_121 {
    public static void main(String[] args) {

        int arr[] = {7,1,5,3,6,4};
        int minPrice=arr[0];
        int maxProfit=0;    

        for(int i=0;i<arr.length;i++){
            minPrice=Math.min(minPrice,arr[i]);
            maxProfit=Math.max(maxProfit,arr[i]-minPrice);
        }
        System.out.println(maxProfit);
    }
    
}
