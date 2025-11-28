package Function;

import java.util.Arrays;
import java.util.Comparator;

public class Functiondemo1 {
    public static void main(String[] args) {
        //创建一个数组进行倒序排序
        Integer[] arr = {1,4,3,6,2,9,5};
        //1.重写抽象方法
        Arrays.sort(arr,new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });
        System.out.println(Arrays.toString(arr));
        System.out.println("=============================");

        //2.lambda表达式
        Arrays.sort(arr,(o1, o2) ->o2-o1);
        System.out.println(Arrays.toString(arr));

        //3.方法引用
        //表示使用functiondemo1中的substrction方法
        Arrays.sort(arr,Functiondemo1::substrction);
        System.out.println(Arrays.toString(arr));

    }

    //可以是java已经写好的，也可以是一些第三方的工具类
    public static int substrction(int a,int b){
        return b-a;
    }
}
