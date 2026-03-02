class Demo {
    void show() {
        System.out.println("Object is in use");
    }
}

public class GarbageCollector {

    public static void main(String[] args) {

        System.out.println("Program Started");

        try {
            Demo d1 = new Demo();
            Demo d2 = new Demo();

            d1.show();
            d2.show();

            d1 = null;
            d2 = null;

            System.gc();  
            System.out.println("Garbage Collector Requested");

        } catch (Exception e) {
            System.out.println("Exception handled");
        } finally {
            System.out.println("Finally block executed");
        }

        System.out.println("Program Ended");
    }
}