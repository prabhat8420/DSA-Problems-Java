package MethodsInJava;

class ReturnType {
    public static int func() {
        System.out.println("hello");
        System.out.println("World!");
        return 3;
    }
    public static void main(String[] args) {
        System.out.println(func());
        func();
    }
}