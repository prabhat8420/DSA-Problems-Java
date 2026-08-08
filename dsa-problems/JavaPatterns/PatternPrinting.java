package JavaPatterns;

import java.util.Scanner;
class PatternPrinting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // int row = sc.nextInt();
        // int a = 1;
        // for(int i = 1;i<=row;i++){
        //     for(int j = 1;j<=i;j++){
        //         System.out.print(a + " ");
        //         a++;
        //     }
        //     System.out.println();
        // }


        // int row = sc.nextInt();

        // for(int i = 1;i<=row;i++){
        //     for(int j = 1;j<=i;j++){
        //         if((i+j)%2 == 0){
        //             System.out.print("1 ");
        //         }
        //         else System.out.print("0 ");
        //     }
        //     System.out.println();
        // }


        // int row = sc.nextInt();
        // for(int i = 1;i<=row;i++){
        // int a = 1;
        //     for(int j = 1;j<=i;j++){
        //         System.out.print(a + " ");
        //         a = a+2;
        //     }
        //     System.out.println();
        // }


        // int row = sc.nextInt();
        // for(int i = 1;i<=row;i++){
        //     for(int j = 1;j<=row-i;j++){
        //         System.out.print("  ");
        //     }
        //     for(int k = 1;k<=i;k++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //   int row = sc.nextInt();
        // for(int i = 1;i<=row;i++){

        //     for(int j = 1;j<=row-i;j++){
        //         System.out.print("  ");
        //     }
        //     for(int k = 1;k<=i;k++){
        //         System.out.print(k + " ");
        //     }
        //     System.out.println();
        // }


        // int row = sc.nextInt();
        // for(int i = 1;i<=row;i++){

        //     for(int j = 1;j<=row-i;j++){
        //         System.out.print("  ");
        //     }
        //     for(int k = 1;k<=row;k++){
        //         System.out.print("*" + " ");
        //     }
        //     System.out.println();
        // }


        // int row = sc.nextInt();
        // for(int i = 1;i<=2*row-1;i++){
        //     if(i<=row){
        //         for(int j = 1;j<=row-i;j++){
        //             System.out.print("  ");
        //         }
        //         for(int k = 1;k<=2*i - 1;k++){
        //             System.out.print("* ");
        //         }
        //     }
        //     else{
        //         // int n = i;
        //         for(int j = 1;j<=i-row;j++){
        //             System.out.print("  ");
        //         }
        //         for(int k = 1;k<=i;k++){
        //             System.out.print("* ");
        //             // n-=2;
        //         }
        //     }
        //     System.out.println();
        // }

//        int row = sc.nextInt();
//        for(int i = 1;i<=2*row-1;i++)
//            System.out.print("* ");
//        System.out.println();
//        for(int i = 1;i<=row;i++){
//            for(int j = 1;j<=row-i;j++){
//                System.out.print("* ");
//            }
//            for(int k = 1;k<=2*i-1;k++){
//                System.out.print("  ");
//            }
//            for(int k = 1;k<=row-i;k++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


        int row = sc.nextInt();
        for(int i = 1;i<=2*row-1;i++) {
            for (int j = 1; j <= 2 * row - 1; j++) {
                int a = i, b = j;
                if (i > row) a = 2 * row - i;
                if (j > row) b = 2 * row - j;
                System.out.print(Math.min(a, b) + " ");
            }
            System.out.println();
        }
    }
}