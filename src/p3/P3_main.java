package p3;

public class P3_main {
    public static void main(String[] args) {
        //---------Test----------
        int[][] testArrays = {
                {1, 2, 3, 4},           // 1. Test sollte = 3
                {1, 1, 2, 3},           // 2. Test sollte = 2
                {5, 6, 7, 5},           // 3. Test sollte = 6
                {9, 9, 9, 9},           // 4. Test sollte = -1
                {},                     // 5. Test sollte = -1
                {42},                   // 6. Test sollte = -1
                {2, 3, 4, 5, 3},        // 7. Test sollte = 4
                {1, 2, 3, 4, 5, 6, 7},  // 8. Test sollte = 6
                {-1, -2, -3, -1},       // 9. Test sollte = -2
                {-1, -2, -3, -4},       //10. Test sollte = -3
                {-1, -2, -3, -5, 3},    //11. Test sollte = 3
        };

        for (int i = 0; i < testArrays.length; i++) {
            int resultBlatt = methodeBlatt(testArrays[i]);
            int resultMeine = methodeMeine(testArrays[i]);
            System.out.println("Test Blatt " + (i + 1) + ": " + resultBlatt + "      Test Meine " + (i + 1) + ": " + resultMeine);
        }
    }

    //-------Vom Blatt--------------
    public static int methodeBlatt(int[] a) {
        int max = -1;
        int k = a.length - 1;
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < k; j++) {
                if (a[j] > a[i]) {
                    max = a[j];
                }
            }
        }
        return max;
    }

    //--------Meine Methode----------
    public static int methodeMeine(int[] a) {
        if (a == null || a.length < 2) {
            return -1;                          //Array zu klein oder leer =-1
        }
        int max = 0;                            //Maximalen Betrag bestimmen
        for (int i = 0; i < a.length; i++) {    //Array durcharbeiten
            int Betrag = a[i];                  //Betrag des Arrays bestimmen
            if (Betrag < 0) {
                Betrag = -1 * Betrag;
            }
            if (Betrag > max) {                 //Max bestimmen
                max = Betrag;
            }
        }
        int secMax = -1;  //Zweites Max bestimmen und -1, falls keine Treffer
        for (int i = 0; i < a.length; i++) {   //Array durcharbeiten
            int Betrag = a[i];                 //Betrag des Arrays bestimmen
            if (Betrag < 0) {
                Betrag = -1 * Betrag;
            }
            if (Betrag < max && Betrag > secMax) {
                secMax = Betrag;               //Zweites Max bestimmen
            }
        }
        if (secMax == -1) {
            return -1;                         //falls kein zweites Max gefunden =-1
        }

        for (int i = 0; i < a.length; i++) {   //positive Version des secMax in Array suchen
            if (a[i] == secMax) {
                return secMax;                 //falls positives secMax = secMax
            }
        }
        return -secMax;                        //falls kein positives secMax = -secMax (negativ)
    }
}



