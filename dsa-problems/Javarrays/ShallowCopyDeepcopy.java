package Javarrays;

import java.util.Arrays;
import java.util.Scanner;
class ShallowCopyDeepcopy{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {10,20,30,40};
        int[] x = arr;   //x is shallow copy of arr
        x[0] = 100;
        System.out.println(arr[0]);
        // x and arr is pointing the address of the array


        int a = 4; // integer 4 bytes leta hai
        int[] brr = {10,20,30,40}; // 16 bytes

        int[] y = Arrays.copyOf(brr,brr.length); // deep copy
        // y me brr ka copy bn gaya
        y[0] = 100;
        System.out.println(y[0]);
        System.out.println(brr[0]);
    }
}
