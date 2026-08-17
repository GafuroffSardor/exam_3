package vazifa4;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    static void main() {

        /*

        Map implementatsiyalari:


        HashMap — tartibsiz  | bir marta null ga ishlatish mumkin  |  tez ishlash .

        LinkedHashMap — qo'shilish tartibida  |  keyda bir marta null ishlatish mumkin  | ordering kere bolsa .

        TreeMap — saralangan  |  null ga ruhsat bermaydi  |  saralangan bolishi kere bolsa .


         */

        Map<String, Integer> m1 = new HashMap<>();
        m1.put("Ali", 20);
        m1.put("Vali", 25);
        m1.put("doston", 35);


        System.out.println("HashMap: ");
        for (Map.Entry<String, Integer> e : m1.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

        System.out.println("===========================");

        System.out.println("LinkedHashMap: ");
        Map<String, Integer> m2 = new LinkedHashMap<>();
        m2.put("Vali", 25);
        m2.put("Ali", 20);
        m2.put("doston", 35);

        for (Map.Entry<String, Integer> e : m2.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

        System.out.println("===========================");

        System.out.println("TreeMap: ");
        Map<String, Integer> m3 = new TreeMap<>();
        m3.put("Ali", 20);
        m3.put("Vali", 25);
        m3.put("doston", 35);

        for (Map.Entry<String, Integer> e : m3.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

    }

}
