package oops;


public class MethodOverLoading {

    // 1. Wrapper type
//    static void getNumber(Integer a, Integer b) {
//        System.out.println("Integer version");
//    }

    // 2. Wrapper Long
    static void getNumber(Long a, Long b) {
        System.out.println("Long Wrapper version");
    }

    // 3. Primitive long (IMPORTANT)
//    static void getNumber(long a, long b) {
//        System.out.println("long primitive version");
//    }

    // 4. Varargs (must be last)
    static void getNumber(int a, int ...b) {
        System.out.println("varargs version");
    }

    // 5. byte version
    static void getNumber(byte a, byte b) {
        System.out.println("byte version");
    }

    public static void main(String[] args) {

        // int literals → 3,5 are int by default
        getNumber(3, 5);

        // OUTPUT?
        // 👉 long primitive version
        // Reason: int → long (widening) preferred over boxing
    }
}