/**
 * Array Problems - Common problem-solving patterns
 * Topics: Two Pointers, Prefix Sum, Sliding Window
 */
public class ArrayProblems {

    // Two Sum Problem
    public static boolean twoSum(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) return true;
            else if (sum < target) left++;
            else right--;
        }
        return false;
    }

    // Find Duplicates using frequency count
    public static void findDuplicates(int[] arr) {
        System.out.println("Duplicates: ");
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i] + " ");
                    break;
                }
            }
        }
        System.out.println();
    }

    // Rotate Array
    public static void rotateArray(int[] arr, int k) {
        k = k % arr.length;
        reverse(arr, 0, arr.length - 1);
        reverse(arr, 0, k - 1);
        reverse(arr, k, arr.length - 1);
    }

    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        System.out.println("Two Sum (target=9): " + twoSum(arr, 9));
        
        int[] arr2 = {1, 2, 3, 2, 4, 5, 5};
        findDuplicates(arr2);
    }
}
