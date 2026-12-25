import java.util.Scanner;
public class Question_05 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] nums = {4, 3, 6, 7, 11, 9};

        int n = nums.length;

        for(int i = 0; i < n-1; i++){
            for(int j = 0; j < n-i-1; j++){

                // Step 5: Compare adjacent elemets
                if(nums[j] > nums[j+1]){

                    // Swap elements
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;

                }
            }
        }

        System.out.println("Sorted Array: ");

        for(int i = 0; i < n; i++){
            System.out.print(nums[i]+ " ");
        }
        
        
    }

}
