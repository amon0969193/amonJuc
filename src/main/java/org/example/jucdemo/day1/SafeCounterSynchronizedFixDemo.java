package org.example.jucdemo.day1;

import com.sun.corba.se.impl.orbutil.concurrent.Sync;

public class SafeCounterSynchronizedFixDemo {
    public static int count = 0;

    // 核心作用：作为 synchronized 的“监视器锁（Monitor Lock）”
    //也就是说 —— 它是一个用来加锁的“钥匙”或“门把手”，让多个线程在访问共享资源时，能排队进入临界区，避免并发冲突。
    //技术细节解析：
    //1. 为什么用 Object？
    //在 Java 中，任何对象都可以作为锁，因为每个对象都有一个内置的“监视器（monitor）”  （详见md文档  每个对象都有一个内置的监视monitor.md）

    //Object 是最轻量、最通用的选择
    //2. 为什么是 static？
    //因为 count 是 static 变量（类级别共享），所以锁也必须是 static，确保所有线程使用的是同一个锁对象
    //如果你写成 final Object lock = new Object();（非 static），那每个线程会拿到不同的锁 → 锁失效！
    //3. 为什么是 final？
    //防止锁对象被意外修改（比如 lock = null;），保证锁的稳定性
    //虽然不是必须，但属于最佳实践
    //什么时候需要自己定义 lock 对象？
    //当你想：
    //
    //给某个特定的共享资源加锁（如 count）
    //不想锁住整个方法或对象
    //需要细粒度控制同步范围
    private static final Object lock = new Object(); //专用于保护 count

    public static void main(String[] args) throws InterruptedException {
        Runnable runnable = () -> {
            for (int i = 0; i < 100000; i++) {
                synchronized (lock) {
                    //count++ 的底层执行步骤：
                    //1. 读取 count 的值（从内存到寄存器）
                    //2. 将值 +1
                    //3. 写回 count（从寄存器到内存）
                   // 在多线程环境下，两个线程可能同时执行这三步，导致“覆盖写入”，从而丢失更新。
                    count++;
                }
            }
        };
        Thread thread = new Thread(runnable);
        Thread thread1 = new Thread(runnable);

        thread.start();
        thread1.start();
        thread.join();
        thread1.join();
        System.out.println("最终结果: " + count); // ✅ 一定是 2000



    }
}
