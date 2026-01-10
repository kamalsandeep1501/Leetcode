import java.util.*;
public class Leetcode_1249 {
    public static void main(String[] args) {
        String s="lee(t(code))e)";
        Set<Integer> removeIndex = new HashSet<>();
        Stack<Integer> stack = new Stack<>();

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(c=='('){
                stack.push(i);
            }else if(c==')'){
                if(stack.isEmpty()){
                    removeIndex.add(i);
                }else{
                    stack.pop();
                }
            }
        }
        while(!stack.isEmpty()){
            removeIndex.add(stack.pop());
        }
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(!removeIndex.contains(i)){
                sb.append(s.charAt(i));
            }
        }




    }
    
}
