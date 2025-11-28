package Thread;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

public class treaddemo1 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        /*
        1. 自己定义一个类，实现Callable接口
        2. 重写call方法，是有返回值的

        1. 创建自己定义的类的对象，表示多线程要执行的任务
        2. 创建Future对象（Future是个接口，所以要创建它的实现类FutureTask的对象），管理多线程运行的结果
        3. 创建Thread对象，并启动
         */
        //创建自己的类，表示要执行的任务
        MyCallable mc =new MyCallable();
        //管理返回值结果
        FutureTask<Integer> ft=new FutureTask<>(mc);
        //参数是管理返回值结果的
        Thread t1 =new Thread(ft);
        t1.start();

        Integer r = ft.get();//从FutureTask对象获取返回值结果
        System.out.println(r);
    }
}
