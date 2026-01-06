public class Leetcode_5 {
    static int expandAroundCenter(String s,int left,int right){
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            left--;
            right++;
        }
        return right-left-1;
    }

    public static void main(String[] args) {
        String s ="babad";
        int start=0;
        int end=0;
        for(int i=0;i<s.length();i++){
            // odd length
            int l1=expandAroundCenter(s,i,i);
            // even length
            int l2=expandAroundCenter(s,i,i+1);

            int l=Math.max(l1,l2);
            if(l>end-start){
                start=i-(l-1)/2; // calculate start index
                end=i+l/2;// calculate end index
            }
        }   
        System.out.println(s.substring(start,end+1));
    }
    

}
