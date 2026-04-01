
import java.util.Scanner;
public class Output_Array {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        int[] arr={1,2,6,5,7,9,44};
//        System.out.println(arr.length);
//        int n = arr.length;
//        for (int i =0; i<n;i++){
//            System.out.print(arr[i]+" ");
//        }

            //input
            int[] karan = new int[7];
            for (int i=0;i<7;i++){

                karan[i]=sc.nextInt();;
                //System.out.print(karan[i]+" ");
            }
            //output
        for(int i=0;i<7;i++){
            int x = karan[i]*karan[i];
            System.out.print(x+" ");
        }

        }
    }


