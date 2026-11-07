import java.util.*;
public class Permutation {
  static  void   permu(int[] arr, List<Integer> current){
        if(current.size() == arr.length){
            System.out.println(current);
            return;

        }

        for(int x : arr){
            if(current.contains(x)){
                continue;
            }

            List<Integer>next = new ArrayList<>(current);
            next.add(x);
            permu(arr, next);
        }
    }

    public static void main(String[] args) {

        int arr[] = {1,2,3};
        permu(arr, new ArrayList<>());
        
    }
    
}
