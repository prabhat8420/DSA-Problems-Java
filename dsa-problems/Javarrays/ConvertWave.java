package Javarrays;
import java.util.Scanner;
class ConvertWave{
    public static void convertWave(int[] arr){
        for(int i = 0;i<arr.length-1;i++){
            int temp = arr[i];
            arr[i] = arr[i+1];
            arr[i+1] = temp;
        }
        for(int i = 0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++) {
            arr[i] = sc.nextInt();
        }
        convertWave(arr);
    }
}
