
import java.util.*;

public class leetcode_347{
    public static int [] topFre(int [] nums,int k){
        if(k==nums.length){
            return nums;
        }

        Map<Integer,Integer> countMap=new HashMap<>();
        for(int n:nums){
            countMap.put(n,countMap.getOrDefault(n,0)+1);
        }
        Queue <Integer> heap=new PriorityQueue<>(
            (a,b) -> countMap.get(a) - countMap.get(b)
        );

        for(int n : countMap.keySet()){
            heap.add(n);
            if(heap.size()>k){
                heap.poll();
            }
        }

        int [] topK=new int[k];
        for(int i=0; i<k; i++){
            topK[i]=heap.poll();
        }
        return topK;


   }
    public static void main(String[] args) {
        // TOP K FREQUENY ELEMENTS
        int arr[] = {1,1,1,2,2,3};
        int k = 2;
        int [] res = topFre(arr, k);
        System.out.println(Arrays.toString(res));
     }
}