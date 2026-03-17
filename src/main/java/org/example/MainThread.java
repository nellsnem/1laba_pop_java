package org.example;

public class MainThread extends Thread{
    private final int id;
    private final BreakThread breakThread;
    private final int step;

    public MainThread(int id, int step, BreakThread breakThread) {
        this.id = id;
        this.step = step;
        this.breakThread = breakThread;
    }

    @Override
    public void run() {
        long sum = 0;
        long count = 0;
        long value = 0;

         do{
             sum += value;
             value += step;
             count++;

         } while (!breakThread.isCanStop(id));
        synchronized (System.out) {
            System.out.println("Thread #" + (id+1) + " | Sum: " + sum + " | Elements: " + count);
        }
        }
}