package h2;

public class H2_main {

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 4};
        int[] c = {1, 3, 2};
        int[] d = {1, 2};
        int[] e = {1, 2, 3};

        System.out.println("compareArrays 1 = " + compareArrays(a, b));
        System.out.println("compareArrays 2 = " + compareArrays(a, c));
        System.out.println("compareArrays 3 = " + compareArrays(a, d));
        System.out.println("compareArrays 4 = " + compareArrays(a, e));
        System.out.println("compareArrays 5 = " + compareArrays(a, a));
    }

    public static boolean compareArrays(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length) {
            return false;
        }
        for (int i = 0; i < arr1.length; i++) {
            if (arr1[i] != arr2[i]) {
                return false;
            }
        }
        return true;
    }
}
