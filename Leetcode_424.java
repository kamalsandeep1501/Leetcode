public class Leetcode_424 {
    public static void main(String[] args) {
        String s = "AABABBA";
        int k=2;
        int [] count = new int[26];
        int left=0;
        int right=0;
        int ans=0;
        int maxCount=0;

        while(right<s.length()){
            maxCount=Math.max(maxCount,++count[s.charAt(right)-'A']);

            if(right-left+1 - maxCount > k){
                count[s.charAt(left)-'A']--;
                left++;
            }
            ans=Math.max(ans,right-left+1);
            right++;
         } 

        System.out.println(ans);


    }
    
}

