package Stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;

public class streamdemo2 {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list, "张三", "张五", "刘思", "王五", "张八旦");

        //filter过滤方法，把张开头的留下
//        list.stream().filter(new Predicate<String>() {
//            @Override
//            public boolean test(String s) {
//                //返回值为true留下，为false舍弃
//                return s.startsWith("张");
//            }
//        });
        list.stream()
                .filter(s->s.startsWith("张"))
                .filter(s->s.length()==3)
                .forEach(s-> System.out.println(s));
        //中间方法会返回新的Stream流，原来的Stream流只能使用一次，建议使用链式编程
        //修改Stream流中的数据，不会影响原来集合或数组中的数据

        //limit获取前几个元素，这里是前三个
        list.stream().limit(3).forEach(s-> System.out.println(s));

        //skip跳过前几个元素
        list.stream().skip(4).forEach(s-> System.out.println(s));



    }
}
