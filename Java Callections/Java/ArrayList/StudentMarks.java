import java.util.ArrayList;

public class StudentMarks {
    public static void main(String[] args) {

        ArrayList<Integer> marks = new ArrayList<>();

       marks.add(75);
       marks.add(85);
       marks.add(90);
       marks.add(65);
       marks.add(80);

       System.out.println(marks);

       System.out.println("Total students: " + marks.size());

       marks.set(3, 70);

       marks.remove(0);

       System.out.println(marks);

    }
}