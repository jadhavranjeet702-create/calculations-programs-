import java.util.Scanner;

public class BinarySearchWithInput {
    
    // Method to perform binary search
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            // Find middle index
            int mid = left + (right - left) / 2;
            
            // Check if target is at middle
            if (arr[mid] == target) {
                return mid; // Return index if found
            }
            
            // If target is smaller, search left half
            if (arr[mid] > target) {
                right = mid - 1;
            }
            // If target is larger, search right half
            else {
                left = mid + 1;
            }
        }
        
        return -1; // Return -1 if not found
    }
    
    // Main method to take input and test
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Take array size
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();
        
        // Take array elements (must be sorted)
        int[] arr = new int[size];
        System.out.println("Enter " + size + " sorted elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        
        // Take target element
        System.out.print("Enter element to search: ");
        int target = scanner.nextInt();
        
        // Perform binary search
        int result = binarySearch(arr, target);
        
        // Display result
        if (result == -1) {
            System.out.println("Element not found");
        } else {
            System.out.println("Element found at index: " + result);
        }
        
        scanner.close();
    }
}