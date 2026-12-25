package Sorting;

public class InsertionSort {
    public static void main(String[] args){
    int[] nums = {5, 2, 4, 6, 1, 3};
        int n = nums.length;

        for(int i = 1; i < n; i++){
            int key = nums[i];
            int j = i - 1;

            while(j >= 0 && nums[j] > key){
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j+1] = key;
        }
        System.out.println("Sorted Array: ");
        for(int i = 0; i < n; i++){
            System.out.print(nums[i]+ " ");
        }
    }
}
