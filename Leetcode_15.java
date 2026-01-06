import java.util.*;

public class Leetcode_15 {

    static void twoSum(int[] arr, int i, List<List<Integer>> res) {
        int left = i + 1;
        int right = arr.length - 1;

        while (left < right) {
            int sum = arr[i] + arr[left] + arr[right];

            if (sum < 0) {
                left++;
            } 
            else if (sum > 0) {
                right--;
            } 
            else {
                res.add(Arrays.asList(arr[i], arr[left], arr[right]));
                left++;
                right--;

                // skip duplicates
                while (left < right && arr[left] == arr[left - 1]) left++;
                while (left < right && arr[right] == arr[right + 1]) right--;
            }
        }
    }

    public static void main(String[] args) {
        int num[] = {-1, 0, 1, 2, -1, -4};
        Arrays.sort(num);

        List<List<Integer>> res = new ArrayList<>();

        for (int i = 0; i < num.length && num[i] <= 0; i++) {
            if (i == 0 || num[i] != num[i - 1]) {
                twoSum(num, i, res);
            }
        }

        // ✅ PRINT RESULT
        System.out.println(res);
    }
}
