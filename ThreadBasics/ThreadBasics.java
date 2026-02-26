package ThreadBasics;

public class ThreadBasics {
    public static void main(String[] args){
        CustomThread customThread=new CustomThread();
        customThread.start();

        CustomRunnable customRunnable=new CustomRunnable();
        Thread t1=new Thread(customRunnable);
        t1.start();

        for(int i=0;i<100000;i++) System.out.println(Thread.currentThread().getName());
    }
}