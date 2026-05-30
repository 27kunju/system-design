package creationalPattern.singleton;

import java.io.Serializable;

public class SingletonSerializable implements Serializable {

    private static final long serialVersionUID = 1L;

    private static volatile SingletonSerializable object;

    private SingletonSerializable() {

    }

    public static SingletonSerializable getInstance() {

        if (object == null) {

            synchronized (SingletonSerializable.class) {

                if (object == null) {

                    object = new SingletonSerializable();
                }
            }
        }

        return object;
    }

    protected Object readResolve() {
        return getInstance();
    }
}