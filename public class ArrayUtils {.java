public class ArrayUtils {

    /**
     * Sums all even integers in the provided array.
     */
    public static int sumOfEvens(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int sum = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                sum += num;
            }
        }
        return sum;
    }

    /**
     * Counts how many times a target value appears in an array.
     */
    public static int countOccurrences(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int count = 0;
        for (int num : nums) {
            if (num == target) {
                count++;
            }
        }
        return count;
    }

    // Main method for you to run and debug
    public static void main(String[] args) {
        int[] testArray = {1, 2, 3, 4, 5, 6};
        
        int totalEvens = sumOfEvens(testArray);
        System.out.println("Sum of evens: " + totalEvens);

        int occurrences = countOccurrences(new int[]{2, 2, 2}, 2);
        System.out.println("Occurrences of 2: " + occurrences);
    }
}