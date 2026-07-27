
import java.util.Scanner;

public class SelectionSortWithInput {
    
    // Method to perform selection sort
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        
        // Loop through each element
        for (int i = 0; i < n - 1; i++) {
            // Find the minimum element in unsorted part
            int minIndex = i;
            
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            
            // Swap the found minimum element with the first element
            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;
            }
        }
    }
    
    // Method to print array
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    
    // Main method to take input and test
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Take array size
        System.out.print("Enter array size: ");
        int size = scanner.nextInt();
        
        // Take array elements
        int[] arr = new int[size];
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }
        
        // Display original array
        System.out.println("Original array:");
        printArray(arr);
        
        // Perform selection sort
        selectionSort(arr);
        
        // Display sorted array
        System.out.println("Sorted array:");
        printArray(arr);
        
        scanner.close();
    }
}