package Stream;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class streamdemo1 {
    public static void main(String[] args) {
        //双列集合的Stream获取
        HashMap<String,Integer> map = new HashMap<>();

        map.put("aaaa",1111);
        map.put("bbbb",2222);
        map.put("cccc",3333);
        map.put("dddd",4444);

        //第一种方法：keySet获取到所有的键，形成单列集合
        Set<String> keys = map.keySet();
        keys.stream().forEach(s-> System.out.println(s));

        System.out.println("====================================");

        //第二种方法：EntrySet获取键值对的集合
        Set<Map.Entry<String, Integer>> kvs = map.entrySet();
        kvs.stream().forEach(s-> System.out.println(s));

    }
}
