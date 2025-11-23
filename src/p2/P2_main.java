package p2;

public class P2_main {
    public static void main(String[] args) {
        //--------TESt--------
        int[][] testArrays = {
                {1,2,3,4},          // alle verschieden
                {1,1,2,3},          // Duplikat am Anfang
                {5,6,7,5},          // Duplikat am Ende
                {9,9,9,9},          // alle gleich
                {},                 // leerer Array
                {42},               // nur ein Element
                {2,3,4,5,3},        // Duplikat in der Mitte
                {1,2,3,4,5,6,7},    // große Menge verschieden
                {-1, -2, -3, -1},   // negative Zahlen und nicht verschieden
                {-1, -2, -3, -4},   // negative Zahlen und verschieden
        };

        for (int i = 0; i < testArrays.length; i++) {
            boolean result = pairwiseDifferent(testArrays[i]);
            System.out.println("Test " + (i+1) + ": " + result);
        }
    }//---------Methode----------
    public static boolean pairwiseDifferent(int[] someNumbers) {
        for (int i = 0; i < someNumbers.length; i++) {              //arbeitet Array(a) durch
            for (int j = i + 1; j < someNumbers.length; j++) {      //vergleicht Zellen von Array(a)
                if (someNumbers[i] == someNumbers[j]) {             //wenn Zellen gleich
                    return false;                                       //=false
                }
            }
        }
    return true;                                                        //sonst true
    }
}
