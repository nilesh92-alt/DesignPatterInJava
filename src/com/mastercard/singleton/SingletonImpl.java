package com.mastercard.singleton;

class SingletonCreation {

    // Lazy initialization
    private static SingletonCreation singleton = null;

    private SingletonCreation() {

    }

    public static SingletonCreation createObject() {
        if (singleton == null) {
            singleton = new SingletonCreation();
            return singleton;
        }
        return singleton;
    }

}

class SingletonEager {
    private static final SingletonEager singletonEager = new SingletonEager();

    private SingletonEager() {

    }

    public static SingletonEager getInstance() {
        return singletonEager;
    }
}

class SingletonThreadSafe {

    private static SingletonThreadSafe singletonThreadSafe;

    private SingletonThreadSafe() {

    }

    public static SingletonThreadSafe getInstance() {

        if (singletonThreadSafe == null) {
            synchronized (SingletonThreadSafe.class) {
                if (singletonThreadSafe == null) {
                    singletonThreadSafe = new SingletonThreadSafe();
                    return singletonThreadSafe;
                }
            }
        }
        return singletonThreadSafe;
    }
}

public class SingletonImpl {

    public static void main(String[] args) {
        lazyLoadingObjectCreation();
        eagerLoadingObjectCreation();
        threadSageObjectCreation();
    }

    private static void threadSageObjectCreation() {
        System.out.println("Thread safe object creation");
        System.out.println(SingletonEager.getInstance().hashCode());
        System.out.println(SingletonEager.getInstance().hashCode());
        System.out.println(SingletonEager.getInstance().hashCode());
    }

    private static void eagerLoadingObjectCreation() {
        System.out.println("Eager loading object creation");
        System.out.println(SingletonEager.getInstance().hashCode());
        System.out.println(SingletonEager.getInstance().hashCode());
        System.out.println(SingletonEager.getInstance().hashCode());
    }

    private static void lazyLoadingObjectCreation() {
        System.out.println("Lazy way object creation");
        System.out.println(SingletonCreation.createObject().hashCode());
        System.out.println(SingletonCreation.createObject().hashCode());
        System.out.println(SingletonCreation.createObject().hashCode());
    }
}
