package org.example.jucdemo.day1;

public class ObjectMonitorTest3 {

    //示例2：加入 wait() / notify() —— 展示 Monitor 的完整功能
    private  static final  Object lock = new Object();

    private static  boolean flag = false;

    public static void main(String[] args) {
       new Thread(()->{
           synchronized (lock){
               System.out.println("生产者正在生产数据。。。。。");

               try {
                   Thread.sleep(1000);//业务处理
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }


               flag = true;
               System.out.println("生产者：数据已生产，通知消费者！");
               lock.notify();//唤醒等待的线程
           }

       },"生产者").start();


        new Thread(()->{
            synchronized (lock){
                while (!flag){
                    System.out.println("消费者：数据还没准备好，等待中...");
                    try {
                        lock.wait();//// 释放锁，进入 Wait Set
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }

                }
                System.out.println("消费者：数据已获取，开始消费！");

            }

        },"消费者").start();


    }


}

//想要得到的结果
//生产者：正在生产数据...
//消费者：数据还没准备好，等待中...
//生产者：数据已生产，通知消费者！
//消费者：数据已获取，开始消费！



//实际结果
//生产者正在生产数据。。。。。
//生产者：数据已生产，通知消费者！
//消费者：数据已获取，开始消费！

//问题本质：
//消费者线程在获取锁时，flag 已经是 true 了 —— 所以它根本不会进入 while (!flag) 循环，也就不会调用 wait()！
//修改成这样就会看到上面的结果
//public class ObjectMonitorTest3 {
//
//    private static final Object lock = new Object();
//    private static boolean flag = false;
//
//    public static void main(String[] args) {
//        // 先启动消费者
//        new Thread(() -> {
//            synchronized (lock) {
//                while (!flag) {
//                    System.out.println("消费者：数据还没准备好，等待中...");
//                    try {
//                        lock.wait();
//                    } catch (InterruptedException e) {
//                        throw new RuntimeException(e);
//                    }
//                }
//                System.out.println("消费者：数据已获取，开始消费！");
//            }
//        }, "消费者").start();
//
//        // 稍等一下，让消费者先拿到锁
//        try {
//            Thread.sleep(500);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//
//        // 再启动生产者
//        new Thread(() -> {
//            synchronized (lock) {
//                System.out.println("生产者正在生产数据。。。。。");
//                try {
//                    Thread.sleep(1000);
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//                flag = true;
//                System.out.println("生产者：数据已生产，通知消费者！");
//                lock.notify();
//            }
//        }, "生产者").start();
//    }
//}

//下一步建议：
//你可以动手试试：
//
//把 Thread.sleep(500) 改成 0，观察是否还能看到“等待中...”
//把 while (!flag) 改成 if (!flag)，看看会不会出问题
//最后换成 ReentrantLock + Condition，对比使用方式
//有问题随时问我！我在这儿陪你一起把并发底层搞明白 😊

//❌ 错误写法：
//if (!flag) {
//    lock.wait();
//}
//→ 可能发生“虚假唤醒（Spurious Wakeup）”—— 线程被唤醒，但条件未满足！


//正确写法：

//while (!flag) {
//    lock.wait();



//→ 即使被唤醒，也会再次检查条件，确保安全！


//🧪 实验验证：故意让“消费者”先拿到锁

//new Thread(() -> {
//    synchronized (lock) {
//        System.out.println("消费者：我拿到了锁，flag=" + flag);
//        while (!flag) {
//            System.out.println("消费者：数据还没准备好，等待中...");
//            try {
//                lock.wait();
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//        System.out.println("消费者：数据已获取，开始消费！");
//    }
//}, "消费者").start();

//消费者：我拿到了锁，flag=false
//消费者：数据还没准备好，等待中...
//生产者正在生产数据。。。。。
//生产者：数据已生产，通知消费者！
//消费者：数据已获取，开始消费！


//下一步建议：
//你可以动手试试：
//
//把 Thread.sleep(500) 改成 0，观察是否还能看到“等待中...”
//把 while (!flag) 改成 if (!flag)，看看会不会出问题
//最后换成 ReentrantLock + Condition，对比使用方式
//有问题随时问我！我在这儿陪你一起把并发底层搞明白 😊