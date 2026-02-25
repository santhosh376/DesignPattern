package PrototypeRegistry;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class CollegeStudent extends Student{
    private String university;
    private int gradYear;

    CollegeStudent(){}
    public CollegeStudent(CollegeStudent other) {
        super(other);
        this.university = other.university;
        this.gradYear = other.gradYear;
    }

    public  CollegeStudent clone(){
        return new CollegeStudent(this);
    }
}
