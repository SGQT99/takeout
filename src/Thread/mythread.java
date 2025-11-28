package Thread;

public class mythread extends Thread{
    public void run(){
        //数书写线程要执行的代码
        for (int i = 0; i < 100; i++) {
            System.out.println(getName()+"hello world!");
        }
    }
}
