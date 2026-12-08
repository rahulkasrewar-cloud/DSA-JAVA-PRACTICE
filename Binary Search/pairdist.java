import java.util.Arrays;
public class pairdist {
    public static int smallestDistancePair(int[] nums, int k) {
        Arrays.sort(nums);
        int start = 0;
        int end = nums[nums.length - 1] - nums[0];

        while (start < end) {
            int mid = start + (end - start) / 2;
            int count = countPairsWithDistanceAtMost(nums, mid);

            if (count >= k) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }
    private static int countPairsWithDistanceAtMost(int[] nums, int maxDist) {
        int count = 0;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            while (nums[right] - nums[left] > maxDist) {
                left++;
            }
            count += right - left;
        }
        return count;
    }
    public static void main(String[] args) {
        int[] nums1 = {1, 3, 1};
        int k1 = 1;
        System.out.println("Example 1 Output: " + smallestDistancePair(nums1, k1));
    }
}
