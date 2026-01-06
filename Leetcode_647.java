public class Leetcode_647 {
    static int countPalindrome(String s,int left,int right){
        int count=0;
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            count++;
            left--;
            right++;
        }
        return count;
    }
    public static void main(String[] args) {
        String s ="abc";

        int ans=0;
        for(int i=0;i<s.length();i++){
            ans+=countPalindrome(s,i,i); // odd length
            ans+=countPalindrome(s,i,i+1); // even length
        }
        System.out.println(ans);
    }
    
}
