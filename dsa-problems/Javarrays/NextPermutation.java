package Javarrays;

import java.util.Scanner;
class NextPermutation{
    public static void nextPermutation(int[] arr) {
        int p = -1;
        int len = arr.length;
        for(int i = len-2;i>=0;i--){
            if(arr[i] < arr[i+1]){
                p = i;
                break;
            }
        }
        if(p==-1){
            int i = p+1 , j = len-1;
            while(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
            return;
        }
        for(int i = len-1;i>=0;i--){
            if(arr[i] > arr[p]){
                int temp = arr[i];
                arr[i] = arr[p];
                arr[p] = temp;
                break;
            }
        }
        int i = p+1 , j = len-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        nextPermutation(arr);
        for(int x : arr){
            System.out.println();
        }

    }
}