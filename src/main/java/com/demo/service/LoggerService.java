package com.demo.service;

import com.demo.data.Datastore;
import com.demo.data.FileStore;
import com.demo.enums.Severity;
import com.demo.model.Log;

import java.sql.Timestamp;
import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class LoggerService {
    private static LoggerService instance = null;
    private Datastore datastore = new FileStore();
    private  Set<Log> logSet = new HashSet<>();
    private  Queue<Set<Log>> logQueue = new ArrayDeque<>();
    private Integer timeout;
    ExecutorService eservice = Executors.newFixedThreadPool(10);

    public static LoggerService getInstance() {
            if (instance == null) {
                instance = new LoggerService();
            }
        return instance;
    }

    public void addlog(Log log) {
        synchronized (LoggerService.class ){
            Thread currentThread = Thread.currentThread();
            StackTraceElement[] elements = currentThread.getStackTrace();
            StringBuilder sb = new StringBuilder();

            int counter = 0;
            for (StackTraceElement element :elements){
                if(counter == 0){
                    sb.append(element.toString()).append("\n");
                    counter = 1;
                }else{
                    sb.append("\tat").append(element.toString()).append("\n");
                }
            }
            log.setStackTrace(sb.toString());
            log.setThreadId(Long.toString(currentThread.getId()));
            log.setThreadName(currentThread.getName());
            log.setTimestamp(new Timestamp(System.currentTimeMillis()));
            log.setSeverity(log.getSeverity() == null ? Severity.LOW : log.getSeverity());
            put(logSet, log);
        }

    }

    public void apendlog() {
        //we should handle Exception here
        synchronized (LoggerService.class) {
            put(logQueue, new HashSet<>(logSet));
            flushLogSet();

            eservice.submit(new LogTask(datastore, logQueue));
        }
    }

    private void flushLogQueue() {
        //remove first element in the queue, we should handle Exception here
        logQueue.remove();
    }

    private void flushLogSet() {
        //we should handle Exception here
        logSet.clear();
    }

    private <T> void put(Collection<T> collection , T item){
        collection.add(item);
    }

    private void deleteLog(){}

}
