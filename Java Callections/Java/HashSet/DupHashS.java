import java.util.HashSet;

public class DupHashS {

    public static void main(String[] args) {
        
        HashSet <Integer> numbers = new HashSet<>();

        int[] A={10, 20, 30, 20, 40, 10, 50};

        for(int i=0; i<A.length; i++) {
            numbers.add(A[i]);
        }

        System.out.println(numbers);

    }
}