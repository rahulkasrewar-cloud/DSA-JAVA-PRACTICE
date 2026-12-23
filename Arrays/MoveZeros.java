import java.util.Arrays;

public class MoveZeros {
    public static void move(int[] nums) {

        int insertPos = 0;
        for (int num : nums) {
            if (num != 0) {
                nums[insertPos++] = num;
            }
        }
        while (insertPos < nums.length) {
            nums[insertPos++] = 0;
        }
    }
    public static void main(String[] args) {
        int[] nums1 = {0, 1, 0, 3, 12};
        move(nums1);
        System.out.println("Output 1: " + Arrays.toString(nums1));
    }
}
