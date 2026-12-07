
// Creating thread using Runnable interface
class MyRunnable implements Runnable {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable Thread: " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

// Creating thread by extending Thread class
class MyThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Thread Class: " + i);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println(e);
            }
        }
    }
}

class ThreadDemo {

    public static void main(String[] args) {

        // Creating Runnable thread
        MyRunnable obj = new MyRunnable();
        Thread t1 = new Thread(obj);

        // Creating Thread class object
        MyThread t2 = new MyThread();

        // Setting thread names
        t1.setName("RunnableThread");
        t2.setName("MyThread");

        // Setting priorities
        t1.setPriority(5);
        t2.setPriority(8);

        // Displaying thread information
        System.out.println("Thread 1 Name: " + t1.getName());
        System.out.println("Thread 2 Name: " + t2.getName());

        System.out.println("Thread 1 Priority: " + t1.getPriority());
        System.out.println("Thread 2 Priority: " + t2.getPriority());

        // Starting threads
        t1.start();
        t2.start();

        try {
            // Main thread waits for both threads
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Main thread completed.");
    }
}

