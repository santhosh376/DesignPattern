package Singleton;

public class MultiThreadedSingleton1 {
    private String x;
    private static MultiThreadedSingleton1 multiThreadedSingleton1;

    private MultiThreadedSingleton1() {

    }

    //why method is static?
    //Justify : A static method in Java is a method that is part of a class rather than an MultiThreadedSingleton1 of that class
    public static MultiThreadedSingleton1 createMultiThreadedSingleton1() {
        //DCL - Double Check Locking
        if (multiThreadedSingleton1 == null) {
            synchronized (MultiThreadedSingleton1.class) {
                if (multiThreadedSingleton1 == null) {
                    multiThreadedSingleton1 = new MultiThreadedSingleton1();
                }
            }
        }
        return multiThreadedSingleton1;
    }
}

