package Javarrays;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class ReversThearrayBySwaping{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();

        }
        int i = 0, j = arr.length - 1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        for(int x : arr){   // for each loop used to travers the data Structure
            System.out.print(x + " ");
        }
    }
}