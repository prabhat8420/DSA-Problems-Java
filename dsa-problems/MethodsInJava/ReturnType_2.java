package MethodsInJava;

class ReturnType_2 {
    public static int func(int a) {
        System.out.println("hello");
        if (a > 0) return 5;
        else return 10;
    }

    public static void main(String[] args) {
        int x = func(7);
        System.out.println(3 + x);
    }
}