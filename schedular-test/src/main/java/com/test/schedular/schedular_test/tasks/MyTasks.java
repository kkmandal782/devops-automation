package com.test.schedular.schedular_test.tasks;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class MyTasks {

//    @Scheduled(fixedRate = 2000)
    @Scheduled(cron = "0 38 20 * * ?")
    public void task1() throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " running task1");
        Thread.sleep(4000); // simulate long work
    }

    @Scheduled(fixedRate = 2000)
    public void task2() {
        System.out.println(Thread.currentThread().getName() + " running task2");
    }
}