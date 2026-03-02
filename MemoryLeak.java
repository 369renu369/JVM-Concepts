import java.util.ArrayList;
import java.util.List;

public class MemoryLeak {

    static List<String> list = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("Program Started");

        try {
            for (int i = 0; i < 100000; i++) {
                list.add("Data " + i);  
            }

            System.out.println("Objects stored: " + list.size());

        } catch (Exception e) {
            System.out.println("Exception handled");
        } finally {
            System.out.println("Finally block executed");
        }

        System.out.println("Program Ended");
    }
}