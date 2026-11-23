package understandArraylist;

import java.util.ArrayList; // ArrayList import korte hobe

public class ArrayListExample {
    public static void main(String[] args) {

        // 1. Declaration (String type er ArrayList)
        // Note: Primitive data type (int, double) directly deya jay na, Wrapper class (Integer, Double) dite hoy
        ArrayList<String> iemList = new ArrayList<>();

        // 2. Add Elements (.add())
        iemList.add("KZ Castor");
        iemList.add("Moondrop Chu");
        iemList.add("KZ EDX Ultra");

        // 3. Access Elements (.get())
        System.out.println("First IEM: " + iemList.get(0)); // Output: KZ Castor

        // 4. Update Element (.set())
        iemList.set(1, "Tangzu Wan'er"); // Index 1 er element change kore dilo

        // 5. Remove Element (.remove())
        iemList.remove(2); // Index 2 er element (KZ EDX Ultra) remove hoye jabe

        // 6. Size Check (.size())
        System.out.println("Total IEMs: " + iemList.size()); // Output: 2

        // 7. Loop chalano (For-each loop)
        System.out.println("\nAll IEMs in List:");
        for (String iem : iemList) {
            System.out.println(iem);
        }
    }
}