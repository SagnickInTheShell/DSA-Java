/**
 * Array Basics - Fundamental operations and concepts
 * Topics: Declaration, Initialization, Traversal, Searching
 */
public class ArrayBasics {

    // Basic array operations
    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // Linear Search - O(n)
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // Reverse an array
    public static void reverseArray(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // Find Maximum element
    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) max = num;
        }
        return max;
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        
        System.out.println("Original Array:");
        printArray(arr);
        
        System.out.println("Linear Search for 30: " + linearSearch(arr, 30));
        System.out.println("Maximum Element: " + findMax(arr));
        
        reverseArray(arr);
        System.out.println("Reversed Array:");
        printArray(arr);
    }
}
