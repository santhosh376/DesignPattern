package Builder;

public class SalesClient {
    public static void main(String[] args) {
        // approach 1
        // Problem with below approach -> validation checks can only happen
        // be run after that object creation
        // Name, Batch, Age
        // Age < 0
        // Grad yr < 2015
        // Grad yr > date of birth
//        Student student = new Student();
//        student.age = 12;
//        student.name = "Santhosh";
//        student.university = "NIT Jalandhar";

        // approach 2
        // Problem with below approach
        // This is less readable
        // Parameter passing and parameter missing is error-prone.

        // We might have to create a number of constructors depending on use case.

        // Also might be possible to be unable to create constructor of required type eg:2 constructors with same method signature.

        Student student = new Student("Santhosh" , 25,"IIT");
    }
}
