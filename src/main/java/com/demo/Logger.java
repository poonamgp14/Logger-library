package com.demo;

import com.demo.model.Log;
import com.demo.service.LoggerService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Logger {
    public static void main(String[] args) {
        LoggerService logger = LoggerService.getInstance();
        logger.addlog(new Log("This is a log message"));
        logger.addlog(new Log("This is another log message"));
        logger.addlog(new Log("This is yet another log message"));
        logger.apendlog();


    }
}