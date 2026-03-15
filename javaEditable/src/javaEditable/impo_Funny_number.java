package javaEditable;

public class impo_Funny_number {
    public static void main(String[] args) {
        String s = "lmnop";
        char ch[] = s.toCharArray();
        String b = "";

        for (int i = ch.length - 1; i >= 0; i--) {
            b = b + ch[i];
        }

        int a[] = new int[s.length()];
        int c[] = new int[b.length()];
        for (int i = 0; i < ch.length - 1; i++) {
            a[i] = ((int)(s.charAt(i + 1)) - (int) (s.charAt(i)));
            c[i] = ((int)(b.charAt(i)) - (int)(b.charAt(i + 1)));
        }

        for (int i = 0; i < a.length -1; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < c.length -1; i++) {
            System.out.print(c[i] + " ");
        }

        System.out.println();

        for (int i = 0; i < c.length - 1; i++) {
            if (a[i] == c[i]) {
                System.out.println("It is happy");
            } else {
                System.out.println("It is not");
            }
        }
    }
}