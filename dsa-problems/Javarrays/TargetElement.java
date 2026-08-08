package Javarrays;

import java.util.Scanner;
class TargetElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();

        }
        int target = sc.nextInt();
        boolean found = false;
        for(int i = 0;i<size;i++){
            if(target == arr[i]){
                found = true;
                break;
            }
        }
        if(found)
            System.out.print("Target Element exists in the array !");
        else System.out.println("Taget Element missing in the array");
    }
}