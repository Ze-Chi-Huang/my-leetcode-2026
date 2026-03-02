package org.example;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        // 核心線程數：5，最大線程數：10，空閒線程存活時間：60秒，任務隊列大小：100
        BlockingQueue<Runnable> workQueue = new LinkedBlockingQueue<>(100);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                5, // corePoolSize
                10, // maximumPoolSize
                60, // keepAliveTime
                TimeUnit.SECONDS, // keepAliveTime unit
                workQueue, // task queue
                new ThreadPoolExecutor.CallerRunsPolicy()
        );

        // 提交任務
        for (int i = 0; i < 1000; i++) {
            threadPoolExecutor.execute(() -> {
                System.out.println(Thread.currentThread().getName() + " 正在執行任務");
                try {
                    Thread.sleep(1000); // 模擬任務耗時
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
        }

        // 關閉線程池
        threadPoolExecutor.shutdown();
    }
}