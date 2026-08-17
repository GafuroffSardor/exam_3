package vazifa1;

public class Main {
    public static void main(String[] args) {

        MyArrayList<String> list = new MyArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        System.out.println(list);
        System.out.println(list.get(1));
        System.out.println(list.size());

        list.set(0, "Kotlin");
        System.out.println(list);

        list.remove(2);
        System.out.println(list);

        for (int i = 0; i < list.size(); i++) {

            System.out.println(list.get(i));
        }

        list.get(7);
    }
}