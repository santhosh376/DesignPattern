package Builder;

public class InstructorClient {
    public static void main(String[] args) {
        // approach 1
        // Problem with below approach -> validation checks can only happen
        // Create student object with just batch name, psp, name;
        // psp -> (0,100)
        // batch name -> should match regex
//        Student student = new Student();
//        student.name = "Sachin";
//        student.psp = 99.5;
//        student.batchName = "Academy September";

        //approach 2
        // Problem with below approach
        // This is less readable
        // Parameter passing and parameter missing is error-prone.

        // We might have to create a number of constructors depending on use case.

        // Also might be possible to be unable to create constructor of required type eg:2 constructors with same method signature.

        Student student = new Student("Sachin",99.5,"Academy September");
    }
}
