// Print the sum of the array



import java.util.Scanner;
public class Pt_sum_3 {
    static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Print the size of array: ");
        int n = sc.nextInt();
        //create an array of size n
        int [] arr = new int[n];
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            System.out.print(arr[i] +" ");
        }
        System.out.println();
        //output
        int sum=0;
        for(int i=0 ;i<n;i++){
            sum += arr[i];
     //       System.out.println(sum);
            // if sout here then each step print hogi

        }
        System.out.println("Sum: "+sum);

    }

}

