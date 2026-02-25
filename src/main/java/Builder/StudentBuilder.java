package Builder;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

// approach 4
public class StudentBuilder {

    private String name;
    private int age;
    private boolean isStudent;
    private String university;
    private Double psp;
    private String batchName;
    private int phone;
    private String email;

    public Student build(){
        return new Student(this);
    }
}