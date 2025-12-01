package h1;

public class H1_main {

    public static void main(String[] args) {

        int[] b = {1, 3, 5, 7, 9};
        int[] a = {9, 7, 5, 3, 1};

        System.out.println(istMirrorArray(a, b));
    }

    public static boolean istMirrorArray(int[] a, int[] b) {

        if (a == null || b == null || a.length != b.length) {
            return false;
        }

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[b.length - 1 - i]) {
                return false;
            }
        }

        return true;
    }
}