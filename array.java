
import java.util.Scanner;

public class array{
    public static void main(String[] args) {

        //find max from given array
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n = sc.nextInt();

        int [][] marks = new int[n][n];
        int [][] age = new int[n][n];
        int [][] add = new int[n][n];

        // matrix a


        for(int i = 0;i<marks.length;i++){
            for(int j = 0;j<marks.length;j++){
                System.out.print("Enter marks: ");
                marks[i][j] = sc.nextInt();
            }  
        }


        // matrix b
        for(int i = 0;i<age.length;i++){
            for(int j = 0;j<age.length;j++){
                System.out.print("Enter age: ");
                age[i][j] = sc.nextInt();
            }
        }


        // addition
        for(int i=0;i<add.length;i++){
            for(int j=0;j<add.length;j++){
                add[i][j] = marks[i][j]+age[i][j];
            }
        }


        for (int i = 0; i < add.length; i++) {
            for(int j = 0;j<add.length;j++){
                 System.out.print(add[i][j]+" ");
            }
            System.out.println();
           
            
        }
    }
}