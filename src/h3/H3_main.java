package h3;

import java.util.Arrays;

public class H3_main {

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};
        int[] f = {1, 1, 2};

        System.out.println(compareArraysVal(a, b));
        System.out.println(compareArraysVal(c, a));
        System.out.println(compareArraysVal(d, e));
        System.out.println(compareArraysVal(e, f));
    }

    public static boolean compareArraysVal(int[] a, int[] b) {
        Arrays.sort(a);
        Arrays.sort(b);

        if (a.length != b.length) {
            return false;
        }

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }

        return true;
    }
}
