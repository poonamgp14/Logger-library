package com.demo.data;

import com.demo.model.Log;

import java.util.Collection;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeoutException;

public interface Datastore {

    void appendLog(Collection<Log> logs) throws TimeoutException;
}
