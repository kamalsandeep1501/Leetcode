public class Leetcode_567 {
    public static boolean matches(int[] counts1, int[] counts2) {
        for (int i = 0; i < 26; i++) {
            if (counts1[i] != counts2[i]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        
    String s1 = "ab", s2 = "eidbaooo";
    int[] counts1 = new int[26];
    int [] counts2 = new int[26];
    for (char c : s1.toCharArray()) {
        counts1[c - 'a']++;
        counts2[c - 'a']++;
    }
    for(int i=0;i<s2.length()-s1.length();i++){
        if(matches(counts1,counts2)){
            System.out.println(true);
            return;
        }
        counts2[s2.charAt(i+s1.length())-'a']++;
        counts2[s2.charAt(i)-'a']--;

    }
}
}
    
