package p1;

public class P1_main {
    private static int a =10;       //zum Testen
    public static void main(String[] args) {
        int Ausgabe =squared(a);
        System.out.println(Ausgabe);        //zum Testen
    }

    public static int squared(int a) {   //(a + 1 )^2
        int i = (a + 1) * (a + 1);
        return i;
    }
}
