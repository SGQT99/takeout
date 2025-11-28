package map;

public class Argsdemo1  {
    public static void main(String[] args) {
        int result = getSum(12,3,5,3,8);
        System.out.println(result);
    }

    //底层：可变参数底层是一个数组，只不过不需要我们自己创建，java已经帮我们创建好了
    public static int getSum(int...args){
        int sum=0;
        System.out.println(args);//打印的是数组的地址值

        for(int i:args){
            sum = sum + i;
        }

        return sum;
    }
}
