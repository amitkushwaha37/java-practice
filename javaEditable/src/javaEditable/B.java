package javaEditable;

class B  {
    static int b = 20;

    static {
        System.out.println("In B SB");
        System.out.println("b: " + b);
        System.out.println("b: " + getB0());
    }

    static int getB0() {
        return b;
    }

    public static void main(String[] args) {
        System.out.println("In B main");
        System.out.println("a: "  );
        System.out.println("b: " + b);
    }
}
