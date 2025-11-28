package Stream;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class streamdemo5 {
    public static void main(String[] args) {
        //collect收集流中的数据，放到集合中（List Set Map)
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"张无-男-15","李四-男-16","赵仨-女-30","张八旦-男-28","小红-女-29");
        //注意点：这里使用的是“男”.equals是因为男是固定值，而s.split()不一定有值，如果没有的话，就会导致空指针异常
        list.stream().filter(s->"男".equals(s.split("-")[1])).forEach(s-> System.out.println(s));

        //收集到List集合当中
        List<String> collect = list.stream()
                .filter(s -> "男".equals(s.split("-")[1]))
                .collect(Collectors.toList());
        System.out.println(collect);
        System.out.println("=============================");

        //收集到set集合当中,无重复，这就是区别
        Set<String> set = list.stream()
                .filter(s -> "男".equals(s.split("-")[1]))
                .collect(Collectors.toSet());
        System.out.println(set);
        System.out.println("===========================");

        //收集到map中，需要确定，谁作为值，谁作为键
        //toMap有两个参数：参数一表示键的生成规则，参数二表示值的生成规则
        //参数一：泛型一表示流中数据的类型，泛型二表示键的类型,值同理
        //apply方法，形参是流中的每一个数据，返回值是键或值
        //所以我们应该在方法体中去写如何获取键或值
        //需要注意的是，集合中键不能有重复值
        Map<String, Integer> map = list.stream().filter(s -> "男".equals(s.split("-")[1]))
                .collect(Collectors.toMap(new Function<String, String>() {
                                              @Override
                                              public String apply(String s) {
                                                  return s.split("-")[0];
                                              }
                                          }, new Function<String, Integer>() {
                                              public Integer apply(String s) {
                                                  int age = Integer.valueOf(s.split("-")[2]);
                                                  return age;
                                              }
                                          }
                ));
        System.out.println(map);

        //简化
        Map<String, Integer> map2 = list.stream().filter(s -> "男".equals(s.split("-")[1]))
                .collect(Collectors.toMap( s-> s.split("-")[0],s-> Integer.valueOf(s.split("-")[2])));


        System.out.println(map2);
    }
}
