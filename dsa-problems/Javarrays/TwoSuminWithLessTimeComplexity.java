package Javarrays;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.Scanner;

class TwoSuminWithLessTimeComplexity{
    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;
        while(left < right){
            int sum = numbers[left] + numbers[right];

            if(sum == target){
                return new int[]{left+1,right+1};
            }
            else if(sum > target){
                right--;
            }
            else{
                left++;
            }
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int num = sc.nextInt();
         int numRoot = (int)Math.sqrt(num);

        int left = numRoot-1;
        int right = 1;
        int sum= (int)(Math.pow(left,2)+Math.pow(right,2));
        while(left<right){
            if(sum == num){
                System.out.println(left+" " + right);

            }
            else if(sum < num){
                left++;
            }
            else{
                right++;
            }
        }
    }
}