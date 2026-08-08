package Javarrays;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class MissingNumber{
    public static int missingNumber(int[] arr) {
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            sum += arr[i];
        }
        int sumOfSeries = (arr.length+1)*(arr.length+2)/2;
        int missing = Math.abs(sumOfSeries - sum);
        return missing;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(missingNumber(arr));
    }
}
