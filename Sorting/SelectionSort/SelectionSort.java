package Sorting.SelectionSort;

public class SelectionSort {
    public static void main(String[] args) {
        // Step 1: Declare array
        int[] nums = {4, 3, 6, 7, 11, 9};

        int n = nums.length;

        // Step 2: Selection Sort
        for (int i = 0; i < n - 1; i++) {

            // Assume current element is minimum
            int minIndex = i;

            // Find minimum element in remaining array
            for (int j = i + 1; j < n; j++) {

                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }

            // Step 3: Swap elements
            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;
        }

        // Step 4: Print sorted array
        System.out.println("Sorted Array:");

        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
    
    }
}
