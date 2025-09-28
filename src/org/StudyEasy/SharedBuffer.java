package org.StudyEasy;

import java.util.*;

public class SharedBuffer {
    Queue<Integer> buffer = new LinkedList<>();
    final static int CAPACITY = 5;
    synchronized void produce(int value){
        while(buffer.size() == CAPACITY){
            System.out.println("The Buffer is full. Producer waiting for buffer to be consumed.");
            try {
                wait();
            } catch (InterruptedException e) {
                System.out.println("Thread is interrupted.");
                //return false;
            }
        }

        buffer.offer(value);
        notifyAll();
        System.out.println("Successfully produced element "+value);
        //return true;

    }
    synchronized int consume() throws InterruptedException {
        while(buffer.isEmpty()){
            System.out.println("The buffer is empty. Consumer waiting for producer to produce elements!");
            wait();
        }

        int consumedElement = buffer.poll();
        System.out.println("The element consumed is "+ consumedElement);
        notify();
        return consumedElement;
    }
}
