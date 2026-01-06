import java.util.*;
public class leetcode_271 {
    public static void main(String[] args) {
        List<String> words = Arrays.asList("hello", "world", "leetcode");

        if(words.size()==0){
            System.out.println("");
            return;
        }
        String sep= Character.toString((char)258);
        StringBuilder sb=new StringBuilder();

        for(String word:words){
            sb.append(word).append(sep);
        }

        sb.deleteCharAt(sb.length()-1);

        System.out.println("Encoded string: " + sb.toString());

        // Decoding
        List<String> decodedWords=new ArrayList<>();
        decodedWords = Arrays.asList(sb.toString().split(sep));
        

    }
    
}
