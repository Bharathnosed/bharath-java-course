import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] evenArr = {1, 2, 3, 4};
        System.out.println("Before: " + Arrays.toString(evenArr));
        reverseInPlace(evenArr);
        System.out.println("After: " + Arrays.toString(evenArr));
        int[] oddArr = {10, 20, 30, 40, 50};
        System.out.println("Before: " + Arrays.toString(oddArr));
        reverseInPlace(oddArr);
        System.out.println("After: " + Arrays.toString(oddArr));

    }

    static void reverseInPlace(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;

        }

    }
}
