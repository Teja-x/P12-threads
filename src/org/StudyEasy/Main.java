package org.StudyEasy;

//import org.StudyEasy.SharedBuffer;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

import static java.lang.Thread.sleep;

class MyThread extends Thread {

    MyThread(String threadName){
        super(threadName);
    }

    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
            System.out.println("This is a custom thread! The current Thread is "+Thread.currentThread().getName()+ " . Iteration is "+(i+1));
        }
    }
}

class RunnableThread implements Runnable{

    @Override
    public void run() {
        for(int i = 0; i < 10; i++){
            System.out.println("This is a custom runnable thread! The current Thread is "+Thread.currentThread().getName()+ " . Iteration is "+(i+1));
        }
        //System.out.println("This is a custom runnable thread!" + Thread.currentThread().toString());
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {
       /* Thread creation - using custom class which extends Thread, implementing Runnable interface, Lambda thread (implementing run() of Runnable)
       MyThread thread1 = new MyThread("Thread 1");
       thread1.start();

       Thread thread2 = new Thread(new RunnableThread());
       thread2.setName("Thread 2");
       thread2.start();

       new Thread(() -> {
           System.out.println("This is an anonymous (Lambda) thread!");
           System.out.println(Thread.currentThread().toString());
       }).start();*/

        /*
        Producer - Consumer Problem using Shared Buffer to demonstrate wait(), notify(), notifyAll(), interrupt()
        final int POISON = -1;
        SharedBuffer sharedBuffer = new SharedBuffer();
        Thread producer = new Thread(() ->{
            int i = 1;
            try{
                while(i < 10){
                    sharedBuffer.produce(i++);
                    sleep(100);
                }
                //sharedBuffer.produce(POISON);
            }catch(InterruptedException e){
                System.out.println("Producer interrupted!");
            }
        });
        Thread consumer = new Thread(() -> {
            try{
                while(true){
                    int consumedElement = sharedBuffer.consume();
                    if(consumedElement == -1){
                        break;
                    }
                    sleep(500);
                }
            }catch (InterruptedException e) {
                System.out.println("Consumer interrupted!");
            }
        });
        producer.start();
        consumer.start();
        consumer.join();
        sleep(500);
        consumer.interrupt();*/

        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(2);

        // Producer
        new Thread(() -> {
            try{
                for (int i = 1; i <= 5; i++) {
                    queue.put(i); // blocks if full
                    System.out.println("Produced: " + i);
                }
            }catch(InterruptedException e) {}
        }).start();

        // Consumer
        new Thread(() -> {
            try{
                for (int i = 1; i <= 5; i++) {
                    int item = queue.take(); // blocks if empty
                    System.out.println("Consumed: " + item);
                }
            }catch(InterruptedException e) {}
        }).start();

    }
}