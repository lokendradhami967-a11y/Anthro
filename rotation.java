
import java.util.Arrays;

public class rotation {
    public static void main(String[] args) {
        // left rotation

        int [] arr = {10,20,30,40,50};

        // int first = arr[0];

        // for(int i = 0;i<arr.length-1;i++){
        //     arr[i] = arr[i+1];

        // }
        // arr[arr.length-1] = first;

        // rigth rotation
        
        int n = arr.length;
        int last = arr[n-1];
        for(int i = n-1;i>0;i--){
            arr[i] = arr[i-1];
        }
        arr[0] = last;

        System.out.println(Arrays.toString(arr));
    }
    
}
