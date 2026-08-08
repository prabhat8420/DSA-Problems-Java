package Javarrays;

import java.util.Scanner;
class TwoSum{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();

        }
        int target = sc.nextInt();
        for(int i = 0;i<size;i++){
            for(int j = i+1;j<size;j++){
                if(arr[i] + arr[j] == target){
                    System.out.println("Found");
                    break;
                }
                else System.out.println("Not Found");
            }
        }
    }
}