public class Leetcode_34 {

    // Helper method to find first or last position of target
    static int bound(int[] nums, int target, boolean isFirst) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                if (isFirst) {  // Find first occurrence
                    if (mid == start || nums[mid - 1] != target) {
                        return mid;
                    }
                    end = mid - 1;
                } else {        // Find last occurrence
                    if (mid == end || nums[mid + 1] != target) {
                        return mid;
                    }
                    start = mid + 1;
                }
            } else if (nums[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1; // Target not found
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;

        int firstPos = bound(nums, target, true);  // Find first occurrence
        int lastPos = bound(nums, target, false);  // Find last occurrence

        System.out.println("First position: " + firstPos);
        System.out.println("Last position: " + lastPos);
    }
}
