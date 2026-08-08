package Javarrays;
import java.util.Scanner;
class RotateBy_K_TimesUsingMethod {
    public static void func(int[] arr , int p,int q){
        int i = p,j = q;
        while(i<j){
            int temp =arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
    public static void rotate(int[] arr, int k) {
        k = k%arr.length;
        func(arr , 0,arr.length - 1);
        func(arr , 0 , k-1);
        func(arr , k,arr.length-1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        rotate(arr , k);
    }
}