package com.demo.service;

import com.demo.data.Datastore;
import com.demo.model.Log;

import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeoutException;

public class LogTask implements Runnable {
    private final Datastore datastore;
    private final Queue<Set<Log>> logQueue;

    public LogTask(Datastore datastore, Queue<Set<Log>> logQueue) {
        this.datastore = datastore;
        this.logQueue = logQueue;
    }

    @Override
    public void run() {
        try {
            datastore.appendLog(logQueue.peek());
            logQueue.remove();
        } catch (TimeoutException e) {
            throw new RuntimeException(e);
        }
    }
}
