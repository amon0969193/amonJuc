package org.example.jucdemo.day1;


//验证每个对象都有一个monitor 。监控器
//说明 obj 确实拥有一个 Monitor，可以被 synchronized 使用！
//对象创建完成，准备加锁...
//成功获取锁！
//锁已释放。
public class ObjectMonitorTest {
    public static void main(String[] args) {
        Object obj = new Object();

        System.out.println("对象创建完成，准备加锁...");

        synchronized (obj) {
            System.out.println("成功获取锁！");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("锁已释放。");
    }
}
//常见误区澄清
//❌ 误区1：“只有 synchronized 用 Monitor”
//实际上，wait() / notify() / notifyAll() 也依赖 Monitor
//它们必须在 synchronized 块内调用，否则抛出 IllegalMonitorStateException
//❌ 误区2：“String 或 Integer 不能当锁”
//错！任何对象都可以，包括 String、Integer、数组等
//但不推荐用 String 或 Integer 作锁，因为可能被池化或共享，导致意外死锁


//String lock = "myLock"; // ❌ 不推荐，可能被多个地方复用
//Integer lock = 1;       // ❌ 更危险，自动装箱可能共享对象
//Object lock = new Object(); // ✅ 推荐，专用、独立、安全