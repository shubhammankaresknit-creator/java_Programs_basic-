package Arraysjava;
import java.util.Scanner;
public class OutIn {
    public static void main(String[] args) {
        // int []arr={2,-8,2,67,43,-97};
        // int n=arr.length;
        // System.out.println(n);
        // for(int i=0;i<=arr.length;i++){
        //     System.out.println(arr[i]+" ");
           
        // }
        Scanner sc=new Scanner(System.in);
         
         int[] karan = new int[7];
        // for(int i=0;i<7;i++){
        // System.out.print(karan[i]+" ");
        // }
        
        for(int i=0;i<7;i++){
    karan[i]=sc.nextInt();
        
        }
         for(int i=0;i<7;i++){
        System.out.print(karan[i]+" ");
        }
    }
}
 