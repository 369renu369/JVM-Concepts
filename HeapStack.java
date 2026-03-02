class Person {
    String name;   

    Person(String name) {
        this.name = name;
    }
}

public class HeapStack { 
    static void divide() {
        int a = 10;   
        int b = 0;    
        int c = a / b;   
        System.out.println(c);
    }

    public static void main(String[] args) {

        System.out.println("Program Started");

        try {
            
            Person p = new Person("Renu");
            System.out.println("Person Name: " + p.name);
            divide();

        } catch (ArithmeticException e) {
            System.out.println("Exception Handled: " + e);
        }

        System.out.println("Program Ended");
    }
}