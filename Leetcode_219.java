
import java.util.*;
public class Leetcode_219 {
    public static void main(String[] args) {

        int arr []={1,2,3,1};
        int k=3;
        Set<Integer> set=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                System.out.println(true);
                return;
            }
            set.add(arr[i]);
            if(set.size()>k){
                set.remove(arr[i-k]);
            }
        }
    }
    
}
