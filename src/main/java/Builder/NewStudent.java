package Builder;

public class NewStudent {
    public static void main(String[] args) {
        StudentBuilder studentBuilder = new StudentBuilder();
        studentBuilder.setName("Rohan");
        studentBuilder.setAge(26);
        studentBuilder.setUniversity("VTU");

        // validated object
//        Student st = new Student(studentBuilder);
        Student st = studentBuilder.build();
        StudentBuilder studentBuilder1 = Student.getBuilder();

//        Student student = Student.getBuilder()
//                .setName()
//                .setAge()
//                .setUniversity()
//                .build();
    }
}
