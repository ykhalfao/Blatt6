package h3;

public class H3_main {
    public static void main(String[] args) {
        int [] a = {1,2,3};     // Testwerte aus der Aufgabe
        int [] b = {1,2,4};
        int [] c = {1,3,2};
        int [] d = {1,2};
        int [] e = {1,2,3};
        int [] f = {1,1,2};
        boolean Testausgabe = compareArraysVal(a,c);        //Testausgabe
        System.out.println("Testausgabe = " + Testausgabe); //Testausgabe
    }
public static boolean compareArraysVal(int[] a,int[] b){
        if (a.length!=b.length){                // wenn Arrays nicht gleich lang = false
        return false;
    }
        int treffer = 0;                        // gibt später an wie oft die Zahlen übereinstimmen

            for (int i=0;i<a.length;i++){       // arbeitet alle Zellen (a) durch

                boolean found = false;          // damit falls Zelle i (a) != Zellen (b) = false

                for (int j=0;j<b.length;j++){   // arbeitet alle Zellen (b) durch
                    if (a[i]==b[j]) {               // falls Zelle i (a) == Zelle j (b)
                        found = true;                   // es wurde Zelle = Zelle gefunden
                        break;                          // geht in Zeile 30 weiter
            }
        }

        if (found) {                            // falls Zelle = Zelle
            treffer++;                              //erhöht Anzahl der gleichen Zellen um 1
        }
    }

    return treffer == a.length;                 //gibt true aus, wenn jede Zelle = Zelle sonst false
    }
}
