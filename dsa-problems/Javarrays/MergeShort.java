package Javarrays;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;

class MergeShort{
    public static void mergearr(int[] a , int[] b , int[] c){
        int i = 0;
        int j = 0;
        int k = 0;
        while(i < a.length && j < b.length){
            if(a[i] < b[j]){
                c[k] = a[i];
                i++;
            }
            else{
                c[k] = b[j];
                j++;
            }
            k++;
        }
        while(i<a.length){
            c[k] = a[i];
            i++;
            k++;
        }
        while(j<b.length){
            c[k] = b[j];
            j++;
            k++;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int m = sc.nextInt();
        // int[] arr = new int[n];
        // int[] brr = new int[m];

        // for(int i = 0;i<n;i++){
        //     arr[i] = sc.nextInt();
        // }
        // for(int i = 0;i<m;i++){
        //     brr[i] = sc.nextInt();
        // }
        int[] arr = {1,2,3,4,5};
        int[] brr = {3,6,7,9,10,14};

        // int merge = new int[m+n];
        int[] merge = new int[arr.length + brr.length];
        mergearr(arr,brr,merge);

        for(int i = 0;i<(arr.length + brr.length);i++){
            System.out.print(merge[i] + " ");
        }
    }
}
