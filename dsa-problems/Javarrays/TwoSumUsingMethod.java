package Javarrays;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class TwoSumUsingMethod{
    static boolean twoSum(int[] arr , int target){
        for(int i = 0;i<arr.length;i++){
            for(int j = i+1;j<arr.length;j++){
                if(arr[i] + arr[j] == target){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();

        }
        int target = sc.nextInt();
        boolean found = twoSum(arr,target);
        if(found) System.out.println("Found");
        else System.out.println("Not Found");
    }
}