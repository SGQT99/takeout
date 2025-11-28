package Thread;

public class MyRun implements Runnable{
    @Override
    public void run() {
        for (int i = 0; i < 100; i++) {
            //获取到当前线程的对象
            Thread t = Thread.currentThread();//静态方法
            System.out.println(t.getName()+"helloworld");

        }
    }
}
