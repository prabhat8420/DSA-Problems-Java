package Javarrays;

import java.util.Scanner;
class MinimumElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();

        }
        int min = Integer.MAX_VALUE;
        for(int i = 0;i<size;i++){
            if(arr[i] < min)
                min = arr[i];
        }
        System.out.print(min);
    }
}