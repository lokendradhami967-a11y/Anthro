
import java.util.Arrays;

public class kpoiroted {
    static void  reverse(int[] arr,int left,int rigth){

        while(left<rigth){

            int temp = arr[left];
            arr[left] = arr[rigth];
            arr[rigth] = temp;
            left++;
            rigth--;
        }
    }

    static  void roted(int arr [],int k){
        int n = arr.length;
        k = k % n;

        reverse(arr, 0, n-1);//reverse
        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);

    }
    public static void main(String[] args) {
        int [] arr  = { 10,20,30,40,50};
        int k = 2;
        roted(arr, k);
        System.out.println(Arrays.toString(arr));
    }
}
