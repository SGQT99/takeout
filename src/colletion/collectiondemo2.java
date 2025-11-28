package colletion;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class collectiondemo2 {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();
        collection.add("a");
        collection.add("b");
        collection.add("c");
        //1、迭代器进行遍历
        //不依赖索引，依赖指针进行滑动
        //迭代器在Java中的类是Iterator
        //通过iterator方法得到迭代器对象
        Iterator<String> iterator = collection.iterator();
        //判断当前迭代器是否有元素存在，有返回true进入循环
        while (iterator.hasNext()) {
            String s = iterator.next();
            System.out.println(s);
            if("a".equals(s)){
                iterator.remove();
            }
        }
        System.out.println(collection); //[b, c]
        //注意：迭代器遍历完毕，指针不会复位的，如果需要再次遍历，需要重新创建迭代器
        //循环中只能用一次next方法
        //迭代器遍历是，不能用集合的方法进行增加或删除，但可以用迭代器里的remove进行删除

    }
}
