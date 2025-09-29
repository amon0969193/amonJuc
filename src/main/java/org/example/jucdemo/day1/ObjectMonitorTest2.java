package org.example.jucdemo.day1;


//我们来升级这个例子 → 让它真正展示 Monitor 的“排队、等待、唤醒”功能！

public class ObjectMonitorTest2 {
    //更好的例子：【多线程竞争同一个锁 + 模拟真实场景】
    //目标：让多个线程尝试获取同一个锁，观察它们如何排队、等待、依次执行

    //🧪 示例1：多个线程竞争锁（模拟“抢厕所”）


//    private static final Object lock = new Object(); // 共享锁对象
//
//    public static void main(String[] args) {
//        // 创建 3 个线程，都试图获取同一个锁
//        for (int i = 1; i <= 3; i++) {
//            new Thread(() -> {
//                String threadName = Thread.currentThread().getName();
//
//                System.out.println(threadName + " 尝试获取锁...");
//
//                synchronized (lock) {
//                    System.out.println(threadName + " 成功获取锁！开始工作...");
//
//                    try {
//                        Thread.sleep(1000); // 模拟工作耗时
//                    } catch (InterruptedException e) {
//                        e.printStackTrace();
//                    }
//
//                    System.out.println(threadName + " 工作完成，释放锁。");
//                }
//
//                System.out.println(threadName + " 离开临界区。");
//            }, "线程-" + i).start();
//        }
//    }

    private static final Object lock = new Object();

    public static void main(String[] args) {

        for (int i = 0; i < 10; i++) {

            new Thread(
                    () -> {
                        System.out.println(Thread.currentThread().getName()+"尝试获取锁");
                        synchronized (lock) {
                            System.out.println(Thread.currentThread().getName()+"成功获取锁 ，开始工作");

                            try {

                                Thread.sleep(1000); //完成业务
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                            System.out.println(Thread.currentThread().getName()+"工作完成 释放锁");

                        }
                        System.out.println(Thread.currentThread().getName()+"离开临界区");

                    }
                    ,"Thread--"+i).start();

            //输出
            //Thread--0尝试获取锁
            //Thread--0成功获取锁 ，开始工作
            //Thread--1尝试获取锁
            //Thread--2尝试获取锁
            //Thread--3尝试获取锁
            //Thread--4尝试获取锁
            //Thread--5尝试获取锁
            //Thread--6尝试获取锁
            //Thread--7尝试获取锁
            //Thread--8尝试获取锁
            //Thread--9尝试获取锁
            //Thread--0工作完成 释放锁
            //Thread--0离开临界区
            //Thread--9成功获取锁 ，开始工作
            //Thread--9工作完成 释放锁
            //Thread--9离开临界区
            //Thread--8成功获取锁 ，开始工作
            //Thread--8工作完成 释放锁
            //Thread--8离开临界区
            //Thread--7成功获取锁 ，开始工作
            //Thread--7工作完成 释放锁
            //Thread--7离开临界区
            //Thread--6成功获取锁 ，开始工作
            //Thread--6工作完成 释放锁
            //Thread--6离开临界区
            //Thread--5成功获取锁 ，开始工作
            //Thread--5工作完成 释放锁
            //Thread--5离开临界区
            //Thread--4成功获取锁 ，开始工作
            //Thread--4工作完成 释放锁
            //Thread--4离开临界区
            //Thread--3成功获取锁 ，开始工作
            //Thread--3工作完成 释放锁
            //Thread--3离开临界区
            //Thread--1成功获取锁 ，开始工作
            //Thread--1工作完成 释放锁
            //Thread--1离开临界区
            //Thread--2成功获取锁 ，开始工作
            //Thread--2工作完成 释放锁
            //Thread--2离开临界区
        }

    }


}