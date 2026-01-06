import java.util.*;
public class leetcode217 {
    public static void main(String[] args) {

        int [] li={1,2,4,10,5,1};
        Set <Integer> set=new HashSet<>();
        for(int i:li){
            if(!set.add(i)){
                System.out.println(true);
                return;
            }
        }
        
    }
}