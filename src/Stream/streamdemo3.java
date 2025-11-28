package Stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class streamdemo3 {
    public static void main(String[] args) {
        //map   转换流中的数据类型
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张无-15","李四-16","赵仨-30","张八旦-28");
        //只获取年龄并打印
        //第一个数据类型表示流中原本的数据类型
        //第二个数据类型表示要转成之后的数据类型
        //apply的形参s：依次表示流里面的每一个数据
        //返回值表示转换后的数据
        list.stream().map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                String[] arr = s.split("-");//以“-”分割字符串
                String ageString = arr[1];//获取年龄部分
                int age = Integer.parseInt(ageString);//转换数据类型
                return age;
            }
        }).forEach(s-> System.out.println(s));

        //lambda表达式的写法
        list.stream()
                .map(s->Integer.parseInt(s.split("-")[1]))
                .forEach(s-> System.out.println(s));
    }
}
