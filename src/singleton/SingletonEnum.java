package singleton;

public enum SingletonEnum {
    INSTANCE;

    public void showMessage() {
        System.out.println("Hello from SingletonEnum!");
    }

    public static void main(String[] args) {
        // Teste simples
        SingletonEnum instance1 = SingletonEnum.INSTANCE;
        SingletonEnum instance2 = SingletonEnum.INSTANCE;

        instance1.showMessage();
        instance2.showMessage();

        System.out.println("Are both instances equal? " + (instance1 == instance2));

        // Teste multithread
        Runnable task = () -> {
            SingletonEnum inst = SingletonEnum.INSTANCE;
            System.out.println(Thread.currentThread().getName() + " -> " + inst.hashCode());
        };
        Thread[] threads = new Thread[5];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(task, "Thread-" + i);
            threads[i].start();
        }
    }
}
