public  class leetcode242{
    public static void main(String[] args) {
        String s="cant";
        String t="taic";

        int [] count = new int[26];

        for(int i=0;i<s.length();i++){
            count[s.charAt(i)-'a']++;
            count[t.charAt(i)-'a']--;
        }

        for(int c:count){
            if(c!=0){
                System.out.println(false);
                
            }
        }
    }
}