package Builder;

import java.util.Map;
import java.util.Objects;

public class Student {

    // why we use static here because Student class can point to it's builder
    public static StudentBuilder getBuilder(){
        return new StudentBuilder();
    }
    String name;
    int age;
    boolean isStudent;
    String university;
    Double psp;
    String batchName;
    int phone;
    String email;

    // approach 4
    // This kind of approach helps us to create complex objects,complex validation checks with type safety,readability

    //StudentBuilder is used to set the properties of a Student object.
    //The Student class constructor accepts a StudentBuilder and extracts the properties from it to create a Student object.
    //The build() method in StudentBuilder returns the constructed Student object.
    //This pattern allows for easy creation of Student objects with a fluent and readable syntax, especially when there are many optional properties to set.
    Student(StudentBuilder studentBuilder){
        this.name = studentBuilder.getName();
        this.age = studentBuilder.getAge();

        if(age < 0) throw new RuntimeException();
        if(psp < 0 || psp > 100) throw new RuntimeException();
    }
    // Important Note : Student object will only come into existence once constructor has finished the execution until then you don't have reference to that object.
    // We agree somewhere in the memory you would have created object you will be storing ,but there is no reference
    // If there is no reference garbage collector will immediately clean it as soon as the validation fails.
    // As soon as something fails in constructor the object is cleared from memory.


    // approach 3
    // Step 1: Take all the parameters from the client.  Example : In some JSON format.
    // Step 2: Call the constructor with the parameter passed.
    // -- Validation checks at one place
    // -- Extensible

    //Cons of this approach
    // 1. No type checks
    Student(Map<String , Object> params){
        if(params.containsKey("Name")){

            // Issues with approach 3
            // Explicit type conversion are risky .
            // No compile type safety
            // Possibility of params mistyped eg : instead of "Name" they mistakenly send "Nmae";
            this.name = (String)params.get("Name");
        }
        if(age < 0) throw new RuntimeException();
        if(psp < 0 || psp > 100) throw new RuntimeException();
        //other complex validation checks
    }


    // approach 2
    Student(String name,int age,String university){  //constructor for SalesClient
        if(age < 0) throw new RuntimeException();
        // all other validation checks.
        this.name =  name;
        this.age = age;
        this.university = university;
    }

    // approach 2
    Student(String name,double psp,String batchName){   //constructor for StudentClient
        if(psp < 0 || psp > 100) throw new RuntimeException();
        // all other validation checks
        this.name = name;
        this.psp = psp;
        this.batchName = batchName;
    }
}
