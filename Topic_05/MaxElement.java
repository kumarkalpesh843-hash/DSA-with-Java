package Topic_05;

public class MaxElement {
    public static void main(String[] args){
        int arr[] = {19, 45, 67, 88, 32, 10};
        int max = arr[0], index = 0;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
                index = i;
            }
        }
        System.out.println(max + " max elemet found "+ index+ " index");
    }

}
