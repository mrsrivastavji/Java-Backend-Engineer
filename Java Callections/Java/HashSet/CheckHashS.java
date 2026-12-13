import java.util.HashSet;

public class CheckHashS {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 10, 50, 60};

        HashSet<Integer> unique = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            if (!unique.add(arr[i])) {
                duplicates.add(arr[i]);
            }
        }

        for (int num : unique) {

            if (!duplicates.contains(num)) {
                System.out.println(num);
            }
        }
    }
}

