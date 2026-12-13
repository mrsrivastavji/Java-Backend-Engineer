import java.util.ArrayList;

public class ArrayLmethod {
    public static void main(String[] args) {

        ArrayList<Integer> numbers = new ArrayList<>();

        // Adding elements
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);

        // Accessing elements
        System.out.println(numbers.get(1));

        // Updating an element
        numbers.set(1, 50);

        // Checking an element
        System.out.println(numbers.contains(30));

        // Removing an element
        numbers.remove(Integer.valueOf(10));

        // Getting size
        System.out.println(numbers.size());

        System.out.println(numbers);
    }
}