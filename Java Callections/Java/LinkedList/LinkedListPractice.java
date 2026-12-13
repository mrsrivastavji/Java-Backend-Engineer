import java.util.LinkedList;

public class LinkedListPractice {
    public static void main(String[] args) {

        LinkedList<Integer> number = new LinkedList<>();

        number.add(20);
        number.add(30);
        number.add(40);

        number.addFirst(10);

        number.addLast(50);

        System.out.println(number);

        System.out.println("First element: " + number.getFirst());
        System.out.println("Last element: " + number.getLast());

        number.removeFirst();

        number.removeLast();

        System.out.println(number);

        System.out.println(number.size());

    }
}