package org.example.jucdemo.AtomicXXX;

import java.util.concurrent.atomic.AtomicInteger;

public class AtomicDemo {
//    private static AtomicInteger counter = new AtomicInteger(0);
//    public static void main(String[] args) throws InterruptedException {
//        Runnable task = () -> {
//            for (int i = 0; i < 1000; i++) {
//                counter.incrementAndGet(); // 线程安全自增
//            }
//        };
//
//        Thread t1 = new Thread(task);
//        Thread t2 = new Thread(task);
//        t1.start();
//        t2.start();
//
//        t1.join();
//        t2.join();
//
//        System.out.println("最终结果: " + counter.get()); // 一定是 2000
//    }

    private static AtomicInteger atomicInteger = new AtomicInteger(0);
    public static void main(String[] args) throws InterruptedException {
        Runnable runnable = () -> {
            for (int i = 0; i < 10; i++) {
                atomicInteger.incrementAndGet();
            }
        };

        Thread thread = new Thread(runnable);
        Thread thread1 = new Thread(runnable);
        thread1.start();
        thread.start();
        thread1.join();
        thread.join();
        System.out.println(atomicInteger.get());

    }


}

