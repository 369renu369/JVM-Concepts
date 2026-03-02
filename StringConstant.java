public class StringConstant {

    public static void main(String[] args) {

        try {
            String s1 = "Java";      
            String s2 = "Java";      
            String s3 = new String("Java"); 

            System.out.println(s1 == s2); 
            System.out.println(s1 == s3); 

        } catch (Exception e) {
            System.out.println("Exception handled");
        } finally {
            System.out.println("Program Ended");
        }
    }
}