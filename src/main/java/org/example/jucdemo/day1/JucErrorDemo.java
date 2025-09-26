package org.example.jucdemo.day1;

public class JucErrorDemo {
    public static int count = 0;
    public static void main(String[] args) throws InterruptedException {
        Runnable runnable = () -> {
                for (int i = 0; i < 100000; i++) {
                    count++;
                }
        };
        Thread thread = new Thread(runnable);
        Thread thread1 = new Thread(runnable);

        thread.start();
        thread1.start();
        thread.join();
        thread1.join();
        System.out.println("第一个错误，最终结果: " + count); // ❗可能不是 2000！
        System.out.println("我们用synchronized修复他");

    }
}
