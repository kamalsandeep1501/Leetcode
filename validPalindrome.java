public class validPalindrome {
    public static void main(String[] args) {
        
        String s = "A man h a plan a canal: Panama";

        int left=0;
        int right=s.length()-1;
        s = s.toLowerCase();

        while(left<right){
            char leftChar = s.charAt(left);
            char rightChar = s.charAt(right);

            if(!Character.isLetterOrDigit(leftChar)){
                left++;
            }
            else if(!Character.isLetterOrDigit(rightChar)){
                right--;
            }
            else{
                if(leftChar!=rightChar){
                    System.out.println("false");
                    return;
                }
                else{
                    left++;
                    right--;
                }
            }
        }
    }
    
}
