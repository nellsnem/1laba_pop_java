package org.example;

public class Main {
    private static int threadCount = 3;
    private static int step = 2;
    static int[] time = {7000, 3000, 4000};

    public static void main(String[] args) throws InterruptedException {
        BreakThread breakThread = new BreakThread(threadCount, time);

        for (int i = 0; i < threadCount; i++) {
            new MainThread(i, step, breakThread).start();
        }

        Thread.sleep(100);
        new Thread(breakThread).start();
    }
}
