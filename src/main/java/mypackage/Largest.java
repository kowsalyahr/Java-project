package mypackage;

public class Largest {

    public void run() {
        int arr[] = {10, 50, 30, 90, 7};

        int max = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        System.out.println("Largest: " + max);
    }
}

