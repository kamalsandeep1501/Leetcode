public class Leetcode_238 {
    public static void main(String[] args) {

        // Product of a array except self
        int arr[] = {1,2,3,4};
        int n = arr.length;
        int res [] = new int[n];
        int pre =1, post =1;
        for(int i=0;i<n;i++){
            res[i]=pre;
            pre=pre*arr[i];
        }
        for(int i=n-1;i>=0;i--){
            res[i]=res[i]*post;
            post=post*arr[i];
        }
        for(int i=0;i<n;i++){
            System.out.print(res[i] + " ");
        }

    }
    
}
