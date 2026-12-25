package Topic_05;

public class SecondGreatest {
    public static void main(String[] args){

        int arr[] =  {10, 9, 15, 15, 15, 14};
        int greatest = Math.max(arr[0], arr[1]);
        int secondGreatest = Math.min(arr[0], arr[1]);

        for(int i = 2; i < arr.length; i++){
            if(arr[i] > greatest){
                secondGreatest = greatest;
                greatest = arr[i];
            } else if(arr[i] > secondGreatest && arr[i] < greatest){
                secondGreatest = arr[i];
                
            }
        }
        System.out.println(secondGreatest);

    }

}
