package Javarrays;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
class RotateBy_K_Times{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int[] arr = new int[len];
        int k = sc.nextInt();
        for(int i = 0;i<len;i++){
            arr[i] = sc.nextInt();

        }
        int i = 0 , j = len-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i--;
            j++;
        }
        int p = 0, q = k;
        while(p<q){
            int temp = arr[p];
            arr[p] = arr[q];
            arr[q] = temp;
            p++;
            q--;
        }
        int r = k+1,s = len-1;
        while(r<s){
            int temp = arr[r];
            arr[r]= arr[s];
            arr[s] = temp;
            r++;
            s--;
        }
    }
}
