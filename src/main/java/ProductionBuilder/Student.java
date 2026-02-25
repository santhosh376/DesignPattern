package ProductionBuilder;


import lombok.Getter;

public class Student {
    String name;
    int age;
    boolean isStudent;
    String university;
    Double psp;
    String batchName;
    int phone;
    String email;

    private Student(Builder builder) {
        this.name = builder.getName();
        this.age = builder.getAge();
        this.isStudent = builder.isStudent();
        this.university = builder.getUniversity();
        this.psp = builder.getPsp();
        this.batchName = builder.getBatchName();
        this.phone = builder.getPhone();
        this.email = builder.getEmail();
    }

    public static Builder getBuilder(){  //method
        return new Builder();
    }


     static class Builder{    //inner class
        @Getter
        private String name;
        @Getter
        private int age;
        private boolean isStudent;
        @Getter
        private String university;
        @Getter
        private Double psp;
        @Getter
        private String batchName;
        @Getter
        private int phone;
        @Getter
        private String email;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public boolean isStudent() {
            return isStudent;
        }

        public Builder setStudent(boolean student) {
            isStudent = student;
            return this;
        }

        public Builder setUniversity(String university) {
            this.university = university;
            return this;
        }

        public Builder setPsp(Double psp) {
            this.psp = psp;
            return this;
        }

        public Builder setBatchName(String batchName) {
            this.batchName = batchName;
            return this;
        }

        public Builder setPhone(int phone) {
            this.phone = phone;
            return this;
        }

        public Builder setEmail(String email) {
            this.email = email;
            return this;
        }

        public Student build(){
            return new Student(this);
        }

    }

}
