package array_sorting;

import java.util.Scanner;

public class BubbleSorting {
    public static int[] sortArray(int[] nums) {
        for(int i = 0;i<nums.length;i++){



//            boolean flag = true;
//            for(int j = 0;j<nums.length-1;i++){
//                if(nums[i] > nums[i+1]) {
//                    flag = false;
//                    break;
//                }
//            }
//            if(flag) return  nums;


            boolean swaps = true;
            for(int j = 0;j<nums.length-1-i;j++){
                if(nums[j] > nums[j+1]){
                    int temp = nums[j];
                    nums[j] = nums[j+1];
                    nums[j+1] = temp;
                    swaps = false;
                }
            }
            if(swaps) return nums;
        }
        return nums;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];

        for(int i = 0;i<size;i++){
            arr[i] = sc.nextInt();
        }
        sortArray(arr);
    }
}