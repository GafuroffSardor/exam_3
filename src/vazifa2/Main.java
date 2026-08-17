package vazifa2;

import javax.swing.*;
import java.util.TreeSet;

public class Main {
    static void main() {

        Student student1 = new Student("Ali", "Karimov", 19);
        Student student2 = new Student("Ali", "Toshev", 22);
        Student student3 = new Student("Bekhzod", "rasulov", 21);
        Student student4 = new Student("Dilshod", "Aliev", 23);
        Student student5 = new Student("Zafar", "Nazarov", 18);


        TreeSet students = new TreeSet<>();
        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);
        students.add(student5);

        students.forEach(System.out::println);

    }
}
