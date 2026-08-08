package ArrayList;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
class ArrayListDSA{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();

        arr.add(23);
        arr.add(15);
        arr.add(26);
        arr.add(42);

        int n = arr.size();
        System.out.println(arr.get(3)); // arr[2]
        arr.set(3,35);  // arr[3] = 35

        System.out.println(arr); // not traversing the array

        for(int i = 0;i<n;i++){
            System.out.print(arr.get(i) + " ");
        }
        for(int ele : arr){
            System.out.print(ele + " ");

        }
        System.out.println();
        // 23,15,26,35
        arr.add(56); // 23 , 15 , 26 , 35 , 56
        arr.add(2,78);  // 23 , 15 , 78 , 26 , 35  , 56

        System.out.println(arr);

        /* Collections.reverse(arr);
            this also can be used to reverse the arrayList
            System.out.print(arr);
        */


        // Swaping manually
        int i = 0 , j = arr.size() - 1;
        while(i<j){
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }
        System.out.println(arr);
    }
}