package creationalPattern.singleton;

public class singletonReflection {
    private static volatile singletonReflection instance;

    private  singletonReflection() {

        if (instance != null) {
            throw new RuntimeException(
                    "Use getInstance() method");
        }
    }

    public static singletonReflection getInstance() {

        if (instance == null) {
            synchronized (singletonReflection.class) {
                if (instance == null) {
                    instance = new singletonReflection();
                }
            }
        }

        return instance;
    }
}
