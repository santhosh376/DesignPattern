package Singleton;

public class Main {
    public static void main(String[] args) {
        MySingeObjectClass o1 = MySingeObjectClass.createInstance();
        MySingeObjectClass o2 = MySingeObjectClass.createInstance();
        System.out.println("DEBUG");
    }
}
