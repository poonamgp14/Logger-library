package com.demo.data;

import com.demo.model.Log;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.Collection;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeoutException;

public class FileStore implements Datastore {
    @Override
    public void appendLog(Collection<Log> logs) throws TimeoutException {
        //this is where bytes from Serialized Log obect will be written to file, we can use FileOutputStream and ObjectOutputStream to write the log object to file
        try {
            File file = new File("logs.txt");
            FileOutputStream fos = new FileOutputStream(file);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            for ( Log log : logs){
                oos.writeObject(log);
            }
            oos.close();
            fos.close();
        }catch(Exception ex){
            throw new RuntimeException("Error while writing log to file", ex);
        }
    }
}
