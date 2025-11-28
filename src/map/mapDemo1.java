package map;

import java.util.HashMap;
import java.util.Map;

public class mapDemo1 {
    public static void main(String[] args) {
        //Map是实现类接口，需要创建它的实现类的对象
        //以下利用多态实现类，<String,String>是泛型
        Map<String,String> m = new HashMap<>();
        //    ↑接口类型         ↑具体实现类

        //利用put添加键值对
        //在添加数据的时候，如果键不存在，那么直接把键值对对象添加到map集合中
        //如果键存在，那么会把原有的键值对对象覆盖，会把被覆盖的值进行返回
        m.put("a","b");
        m.put("c","d");

        System.out.println(m); //{a=b, c=d}

        System.out.println("===========");
        String value = m.put("a","e");
        System.out.println(value); //b
        System.out.println(m); //{a=e, c=d}

        System.out.println("================");
        m.remove("a");
        System.out.println(m);//{c=d}

//        m.clear();
//        System.out.println(m);//集合为空

        //判断键值是否存在
        boolean keyResult = m.containsKey("c");
        System.out.println(keyResult);//true
        boolean valueResult = m.containsValue("e");
        System.out.println(valueResult);//false

        boolean emptyResult = m.isEmpty();
        System.out.println(emptyResult);//false
        //集合的大小
        int size =  m.size();
        System.out.println(size);//1

    }
}
