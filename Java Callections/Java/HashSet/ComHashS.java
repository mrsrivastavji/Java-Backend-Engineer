import java.util.HashSet;

public class ComHashS {
    public static void main(String[] args) {
        
        HashSet <Integer> numbers = new HashSet<>();

        int[] A = {10, 20, 30, 40, 50};
        int[] B = {30, 40, 50, 60, 70};

        for (int i = 0; i < A.length; i++) {
            numbers.add(A[i]);            
        }

        for (int i = 0; i < B.length; i++) {

            if(numbers.contains(B[i])) {
                System.out.println(B[i]);
            }
        }
    }
}