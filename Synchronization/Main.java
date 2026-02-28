package Synchronization;

class Counter {

    private int count=0;

    public void increment(){
        synchronized (this){
        count++;
        }
    }

    public int getCount(){
        return count;
    }
}

class MyThread extends Thread{

    Counter counter;
    MyThread(Counter counter,String name){
        super(name);
        this.counter=counter;
    }

    @Override
    public void run(){
//        int cnt=0;
      for(int i=0;i<1000;i++){
          System.out.println("current thread " + currentThread().getName() + " counter value : "+ i);
          counter.increment();
      }
//        System.out.println("count : "+cnt);
    }
}

public class Main {
    public static void main (String[] args) throws InterruptedException {
        Counter counter =new Counter();
        MyThread t1 = new MyThread(counter,"t1");
        MyThread t2 = new MyThread(counter,"t2");
        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(counter.getCount());
    }
}
