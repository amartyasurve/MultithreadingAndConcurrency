package ThreadMethods;

public class MyThread extends Thread{

    MyThread(String name){
        super(name);
    }

    @Override
    public void run(){
        System.out.println("Thread Name : " + Thread.currentThread().getName());
//        System.out.println("Thread State : " + Thread.currentThread().getState());
//        System.out.println("Thread Priority : " + Thread.currentThread().getPriority());
//        System.out.println("Run thread method");
    }
    public static void main(String[] args) throws InterruptedException {
        System.out.println("main methods");
        /*
        * naming a thread
        * create the constructor of myThread class
        * */
        System.out.println("Thread Name : " + Thread.currentThread().getName());
        System.out.println("Thread State : " + Thread.currentThread().getState());
        System.out.println("Thread Priority : " + Thread.currentThread().getPriority());
        MyThread t1=new MyThread("amartya");
        System.out.println("Thread State : " + t1.getState());
        t1.start();
//        System.out.println("Thread State : " + t1.getState());
//        System.out.println("Thread Name : " + Thread.currentThread().getName());
//        Thread.currentThread().join();
        t1.join();
        System.out.println("Thread State : " + t1.getState());


    }
}
