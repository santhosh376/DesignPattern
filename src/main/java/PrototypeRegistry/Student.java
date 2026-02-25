package PrototypeRegistry;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Student {
    private String name;
    private String age;
    private String batchName;
    private double psp;
    private double avgBatchPsp;
    private int phoneNumber;
    private String email;

    Student(){}

    public Student(Student other) {
        this.name = other.name;
        this.age = other.age;
        this.batchName = other.batchName;
        this.psp = other.psp;
        this.avgBatchPsp = other.avgBatchPsp;
        this.phoneNumber = other.phoneNumber;
        this.email = other.email;
    }

    public Student clone(){
        return new Student(this);
    }
}
