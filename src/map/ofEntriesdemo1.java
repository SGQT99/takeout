package map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ofEntriesdemo1 {
    public static void main(String[] args) {
        HashMap<String,String> map=new HashMap<>();

        map.put("asd","hhj");
        map.put("add","has");
        map.put("io","adc");
        //获取所有的键值对对象entry对象
        Set<Map.Entry<String,String>> set = map.entrySet();
        Map.Entry[] arr1 = new Map.Entry[0];
        //为什么要传入一个长度为0的新数组？
        //这样可以确保返回值与期望的类型一致，这个空数组的作用就在此，用于确定返回值的类型
        //常见写法：Map.Entry[] arr2 = set.toArray(new Map.Entry[0]);

        //toArray方法在底层会比较集合的长度跟数组的长度
        //如果集合的长度>数组的长度，此时会根据实际数据的个数，重新创建数组
        //如果集合的长度没有超过数组的长度，此时不会创建新数组
        Map.Entry[] arr2 = set.toArray(arr1);
        //toArray方法有两种形式：
        //返回值是object类型的数组
        //1.Object[] toArray();
        //2.<T> T[] toArray(T[] a);
        //此时调用方法，创建了一个长度为0的新数组，小于set的大小，所以会创建一个新的set长度的数组，并将set中的所有元素赋值到这个新数组中
        //然后返回这个新数组，arr2引用这个新数组

        //此时就创建了一个不可变的map集合
        Map m = Map.ofEntries(arr2);
        System.out.println(m);
    }
}
