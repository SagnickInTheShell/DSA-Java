/**
 * Searching Algorithms - Finding elements in arrays
 * Topics: Linear Search, Binary Search, Ternary Search
 */
public class SearchingAlgorithms {
    
    // Linear Search - O(n)
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }
    
    // Binary Search - O(log n) - works on sorted array
    public static int binarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }
    
    // Ternary Search - O(log n) - divides into 3 parts
    public static int ternarySearch(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        
        while (left <= right) {
            int mid1 = left + (right - left) / 3;
            int mid2 = right - (right - left) / 3;
            
            if (arr[mid1] == target) return mid1;
            if (arr[mid2] == target) return mid2;
            
            if (target < arr[mid1]) {
                right = mid1 - 1;
            } else if (target > arr[mid2]) {
                left = mid2 + 1;
            } else {
                left = mid1 + 1;
                right = mid2 - 1;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50, 60, 70, 80, 90};
        
        System.out.println("Linear Search for 50: " + linearSearch(arr, 50));
        System.out.println("Binary Search for 60: " + binarySearch(arr, 60));
        System.out.println("Ternary Search for 40: " + ternarySearch(arr, 40));
        System.out.println("Linear Search for 100: " + linearSearch(arr, 100));
    }
}
