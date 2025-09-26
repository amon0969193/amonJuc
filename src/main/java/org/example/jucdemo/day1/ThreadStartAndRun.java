package org.example.jucdemo.day1;

public class ThreadStartAndRun
{
    //启动线程，使其进入“就绪”状态，等待 CPU 调度执行。
    //
    //start() 是 Thread 类的方法。
    //它不是直接运行线程中的 run() 方法，而是由 JVM 创建一个新的操作系统线程，然后在新线程中调用 run()。
    //如果你直接调用 thread.run();，那只是在当前线程中顺序执行，没有并发效果！

    //启动线程，使其进入“就绪”状态，等待 CPU 调度执行。
    //
    //start() 是 Thread 类的方法。
    //它不是直接运行线程中的 run() 方法，而是由 JVM 创建一个新的操作系统线程，然后在新线程中调用 run()。
    //如果你直接调用 thread.run();，那只是在当前线程中顺序执行，没有并发效果！



    public static void main(String[] args) {
        Thread thread  =new Thread(()->{
            System.out.println("当前线程名称"+Thread.currentThread().getName());
            System.out.println("线程正在运行...");
        });
        thread.start();  // 启动新线程 → 输出: "当前线程名称: Thread-0"
        thread.run();    // 在主线程中执行 → 输出: "当前线程名称: main"
    }


}
