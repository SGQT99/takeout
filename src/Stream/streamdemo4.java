package Stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.IntFunction;

public class streamdemo4 {
    public static void main(String[] args) {
        //forEach()遍历，需要重写方法
        //方法体：对每一个数据的处理操作

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张无-15","李四-16","赵仨-30","张八旦-28");

        list.stream().forEach(s->System.out.println(s));

        //long count  统计
        long count = list.stream().count();
        System.out.println(count);//流中数据的个数

        //toArray  收集流中的数据，放到数组中
        //1.空参使用，返回值为object类型
        Object[] arr1 = list.stream().toArray();
        for (Object o : arr1) {
            System.out.println(o);
        }
        System.out.println("===============================");
        //2.IntFunction的泛型：具体类型的数组(看流的类型吧）
        // apply的形参，流中数据的个数，要跟数组的长度保持一致
        // 返回值是具体类型的数组
        // 方法体就是创建数组
        //ToArray方法的参数，就只是为了创建一个指定类型的数组
        String[] arr = list.stream().toArray(new IntFunction<String[]>() {
            @Override
            public String[] apply(int value) {
                return new String[value];
            }
        });

        System.out.println(Arrays.toString(arr));

        System.out.println("=================================");
        String[] arr2 = list.stream().toArray(value ->  new String[value]);
        System.out.println(Arrays.toString(arr2));

    }
}
