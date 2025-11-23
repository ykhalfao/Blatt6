package h1;

public class H1_main {
    public static void main(String[] args) {
        int [] a = {1,2,3,4} ;          //a,b,c,d sind die Testwerte aus der Aufgabe
        int [] b = {4,3,2,1} ;
        int [] c = {1,2,3} ;
        int [] d = {3,2,1} ;
        boolean isMirrorArray = isMirrorArray(a,d);
        System.out.println("isMirrorArray = "+isMirrorArray);
    }

    public static boolean isMirrorArray(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[b.length - i - 1]) {
                return false;
            }
        }
        return true;
    }
}
