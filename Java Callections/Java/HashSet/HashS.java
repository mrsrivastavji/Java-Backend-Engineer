import java.util.HashSet;

public class HashS {
    public static void main(String[] args) {

        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(20);
        numbers.add(40);

        System.out.println(numbers);

        HashSet<String> names = new HashSet<>();

        names.add("Shivam");
        names.add("Rahul");
        names.add("Amit");

        System.out.println(names.contains("Shivam"));
        System.out.println(names.size());

        names.remove("Rahul");

        System.out.println(names);
    }
}