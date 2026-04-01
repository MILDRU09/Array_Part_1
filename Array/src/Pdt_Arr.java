

import java.sql.SQLOutput;
import java.util.Scanner;
public class Pdt_Arr {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Print the size of array: ");
        int n = sc.nextInt();
        //create an array of size n
        int [] arr = new int[n];
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            System.out.print(arr[i] +" ");
        }
        System.out.println();
        //pdt code:
        int pdt = 1;
        for (int i = 0; i <n ; i++) {
            pdt = pdt * arr[i];

        }
        System.out.println("Pdt: "+ pdt);
    }
}
