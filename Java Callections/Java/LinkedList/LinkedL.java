import java.util.LinkedList;

public class LinkedL {
    public static void main(String[] args) {

        LinkedList<Integer> numbers = new LinkedList<>();

        numbers.add(20);
        numbers.add(30);

        numbers.addFirst(10);
        numbers.addLast(40);

        System.out.println(numbers);

        System.out.println("First: " + numbers.getFirst());
        System.out.println("Last: " + numbers.getLast());

        numbers.removeFirst();

        System.out.println(numbers);
    }
}