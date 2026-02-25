package Singleton;

public class MySingeObjectClass {
    private String x;
    private static MySingeObjectClass instance;
    private MySingeObjectClass(){

    }
    //why method is static?
    //Justify : A static method in Java is a method that is part of a class rather than an instance of that class
    public static MySingeObjectClass createInstance(){
        //Here is where you will make change?
        if(instance == null){
            instance = new MySingeObjectClass();
        }
        return instance;
    }
}
