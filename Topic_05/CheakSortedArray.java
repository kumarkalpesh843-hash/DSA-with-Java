package Topic_05;

import java.util.Scanner;
public class CheakSortedArray {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        boolean isSorted = true;

        int arr[] = {19, 20, 56, 78, 23, 101, 120};

        for(int i = 0; i < arr.length-1; i++){
            if(arr[i+1] < arr[i]){
                isSorted = false;
                break;
            }

        }
        System.out.println(isSorted? " sorted" );
    }

}
