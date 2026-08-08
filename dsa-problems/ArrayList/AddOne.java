package ArrayList;

// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.Scanner;
import java.util.Vector;
import java.util.Collections;
class AddOne{
    public static Vector<Integer> addOne(int[] arr){
        Vector<Integer> ans = new Vector<>();
        int carry = 1;
        int n = arr.length;
        for(int i = n-1;i>=0;i--){
            if(arr[i]+carry <= 9){
                ans.add(arr[i]+carry);
                carry = 0;
            }
            else{
                ans.add(0);
                carry = 1;
            }
        }
        if(carry == 1) ans.add(1);
        Collections.reverse(ans);
        return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int[] arr = new int[size];
        for(int i = 0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(addOne(arr));
    }
}