package colletion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Consumer;

public class collectiondemo3 {
    public static void main(String[] args) {
        //2、增强for遍历
        //JDK5之后出现的，其内部原理就是一个迭代器
        //只有单列集合和数组可以使用
        Collection<String> collection = new ArrayList<String>();
        collection.add("a");
        collection.add("b");
        collection.add("c");

        for (String s : collection) {
            System.out.println(s);
        }
        //这里的s被改变，不会改变集合中原本的数据

        //lambda表达式遍历
        collection.forEach(s -> System.out.println(s));
    }
}
