package org.example;

public class BreakThread implements Runnable {
    private boolean[] canStop;
    private int threadCount;
    private int[] time;

    public BreakThread(int threadCount, int[] time) {
        this.threadCount = threadCount;
        this.canStop = new boolean[threadCount];
        this.time = time;
    }

    @Override
    public void run() {

        int[] sortedTime = new int[threadCount];
        int[] sortedId = new int[threadCount];

        for (int i = 0; i < threadCount; i++) {
            sortedTime[i] = time[i];
            sortedId[i] = i;
        }
        for (int i = 0; i < threadCount - 1; i++) {
            for (int j = 0; j < threadCount - 1 - i; j++) {

                if (sortedTime[j] > sortedTime[j + 1]) {

                    int tempTime = sortedTime[j];
                    sortedTime[j] = sortedTime[j + 1];
                    sortedTime[j + 1] = tempTime;

                    int tempId = sortedId[j];
                    sortedId[j] = sortedId[j + 1];
                    sortedId[j + 1] = tempId;
                }
            }
        }
        int allTime = 0;

        for (int i = 0; i < threadCount; i++) {
            try {
                Thread.sleep(sortedTime[i] - allTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            allTime = sortedTime[i];
            setCanStop(sortedId[i]);
        }
    }

    synchronized public void setCanStop(int id) {
        canStop[id] = true;
    }

    synchronized public boolean isCanStop(int id) {
        return canStop[id];
    }
}