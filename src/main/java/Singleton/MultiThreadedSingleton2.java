package Singleton;

//Eager initialization
public class MultiThreadedSingleton2 {
    private String x;
    private static MultiThreadedSingleton2 instance = new MultiThreadedSingleton2();

    private MultiThreadedSingleton2(){

    }

    public static  MultiThreadedSingleton2 getInstance(){
        return instance;
    }
}
