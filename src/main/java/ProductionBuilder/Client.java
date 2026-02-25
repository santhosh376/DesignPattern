package ProductionBuilder;

public class Client {
    public static void main(String[] args) {
            Student st = Student.getBuilder()
                    .setName("Rahul")
                    .setAge(26)
                    .setUniversity("NIT Surathkal")
                    .setEmail("abc@gmail.com")
                    .setPhone(123456798)
                    .setPsp(89.09)
                    .setBatchName("Academy Feb")
                    .setStudent(true)
                    .build();
        System.out.println("Debug");

    }

}
