package Topic_05;

import java.util.Arrays;

public class NegaLeftPosRight {
    public static void main(String[] args){
        int arr[] = {10, 20, -56, 19, -12, 19, -10};
        int i = 0, j = 0;

        while(i < arr.length){
            if(arr[i] < 0){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
            i++;
        }
        System.out.println(Arrays.toString(arr));

    }

}
