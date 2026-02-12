import java.util.*;

class Main{
    public static void main(String[] args){
        String txt = "This is the java program";
        System.out.println(txt);
        int [] arr = {1,3,5,2,4,3};
        //Finding Max, Min;
        int max = arr[0];
        int min = arr[0];
        int n = arr.length;
        for(int i = 0; i < n; i++){
            if(arr[i] > max ){
                max = arr[i];
            }
            if(arr[i] < min){
                min = arr[i];
            }
        }
        System.out.println("Max of the array is "+ max + " and Min of the array is " + min);

    }
}