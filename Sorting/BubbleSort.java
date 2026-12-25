package Sorting;

public class BubbleSort {
    public static void main(String[] args){

        int[] num = {4, 3, 6, 7, 11, 9};

        int n = num.length;

        for(int i = 0; i < n-i; i++){
            for(int j = 0; j < n-i-1; i++){
                if(num[j] > num[j + 1]){

                    int temp = num[j];
                    num[j] = num[j+1];
                    num[j+1] = temp;
                }
            }
        }

        System.out.print("Sorted Array:" );

        for(int i = 0; i < n; i++){
            System.out.print(num[i] + " ");
        }
    }


}
