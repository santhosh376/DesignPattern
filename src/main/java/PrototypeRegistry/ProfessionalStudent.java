package PrototypeRegistry;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfessionalStudent extends Student {
    private String companyName;
    private int salary;

    ProfessionalStudent(){}

    ProfessionalStudent(ProfessionalStudent other){
        super(other);  //parent constructor
        this.companyName = other.companyName;
        this.salary = other.salary;
    }

    public ProfessionalStudent clone(){
        return new ProfessionalStudent(this);
    }
}
