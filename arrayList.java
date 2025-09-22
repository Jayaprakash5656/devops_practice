import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();
        names.add("Jayaprakash");
        names.add("Anita");
        names.add("Rahul");
        names.add("Priya");

        for (String name : names) {
            System.out.println(name);
        }
    }
}