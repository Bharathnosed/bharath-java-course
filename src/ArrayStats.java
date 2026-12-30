public class ArrayStats {
    public static void main(String[] args) {
        int[] arr1 = {12, 45, 7, 89, 23};
        int[] arr2 = {-15, -3, -42, -7};

        int maximum1 = findMax(arr1);
        System.out.println(maximum1);
        int maximum2 = findMax(arr2);
        System.out.println(maximum2);
        int minimum1 = findMin(arr1);
        System.out.println(minimum1);
        int minimum2 = findMin(arr2);
        System.out.println(minimum2);
        double average1 = calculateAverage(arr1);
        System.out.println(average1);
        double average2 = calculateAverage(arr2);
        System.out.println(average2);

    }

    static int findMax(int[] nums) {
        int max = nums[0];
        for (int n : nums) {
            if (n > max) {
                max = n;

            }

        }
        return max;
    }

    static int findMin(int[] nums) {
        int min = nums[0];
        for (int m : nums) {
            if (m < min) {
                min = m;
            }

        }
        return min;
    }

    static double calculateAverage(int[] nums) {
        long sum = 0;
        for (int n : nums) {
            sum += n;
        }
        return (double) sum / nums.length;
    }
}
