package PrototypeRegistry;

import lombok.Getter;
import lombok.Setter;

import java.sql.SQLOutput;
@Getter
@Setter

public class Client {
    public static void main(String[] args) {
        Registry<Student> studentRegistry = new Registry<Student>();
        fillRegistry(studentRegistry);

        Student sid = studentRegistry.get("april23batchStudent").clone();
        sid.setName("Sid");

        Student professionalStudent = studentRegistry.get("pro").clone();
        ((ProfessionalStudent) professionalStudent).setCompanyName("Google");

        Student collegeStudent = studentRegistry.get("college").clone();
        ((CollegeStudent) collegeStudent).setGradYear(2024);

        System.out.println("Debug");
    }

    public static void fillRegistry(Registry<Student> registry){
        Student aprBatchStudent = new Student();
        aprBatchStudent.setBatchName("Academy April 23");
        aprBatchStudent.setAvgBatchPsp(89.0);

        registry.register("april23batchStudent", aprBatchStudent);

        CollegeStudent collegeStudent = new CollegeStudent();
        collegeStudent.setGradYear(2021);
        collegeStudent.setUniversity("NIT");
        collegeStudent.setBatchName("UltraVerse");
        collegeStudent.setAvgBatchPsp(89.0);

        registry.register("college", collegeStudent);

        ProfessionalStudent professionalStudent = new ProfessionalStudent();
        professionalStudent.setCompanyName("Cognizant");
        professionalStudent.setSalary(32500);
        professionalStudent.setBatchName("Advanced");
        professionalStudent.setAvgBatchPsp(90.0);

        registry.register("company", professionalStudent);

    }
}


