package map;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class MapDemo2 {
    public static void main(String[] args) {
        Map<String,String> map = new HashMap<>();

        map.put("key1","value1");
        map.put("key2","value2");
        map.put("key3","value3");

        //1、通过键找值进行遍历
        //获取所有的键，放到一个单列集合中
        Set<String> keys = map.keySet();
        for (String key : keys) {
            //利用get方法获取键对应的值
            System.out.println(key+":"+map.get(key)); //key1:value1 key2:value2 key3:value3
        }

        //2、通过键值对对象进行遍历,set集合，泛型
        Set<Map.Entry<String, String>> entrySet = map.entrySet();
        for (Map.Entry<String, String> entry : entrySet) {
            System.out.println(entry.getKey()+":"+entry.getValue());
        }

        //lambda表达式进行遍历
        map.forEach((k,v)->
            System.out.println(k+":"+v)
        );

    }
}
