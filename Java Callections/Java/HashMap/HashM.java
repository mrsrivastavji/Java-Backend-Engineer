import java.util.HashMap;

public class HashM {
    public static void main(String[] args) {

        HashMap<Integer, String> students = new HashMap<>();

        students.put(101, "Rahul");
        students.put(102, "Amit");
        students.put(103, "Priya");
        students.put(104, "Shivam");
        students.put(101, "Rohit");

        
        System.out.println(students);
        System.out.println(students.get(103));
        System.out.println(students.containsKey(102));
        System.out.println(students.size());
    }
}