import java.util.ArrayList;

public class ArrayListExample {

    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        // Adding 5 names
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("David");
        names.add("Emma");

        // Uncommenting the following line will give a compile-time error
        // names.add(10);  // ❌ Error: cannot add Integer to ArrayList<String>

        // Printing names
        System.out.println("Names in the list:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}

