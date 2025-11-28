package colletion;

import java.util.ArrayList;
import java.util.Collection;

public class collectiondeom1 {
    public static void main(String[] args) {
        //注意：Collection是一个接口，我们不能创建他的对象
        //只能创建他的实现类的对象：ArrayList
        Collection<String> c = new ArrayList<>();

        c.add("aaa");

        c.clear();

        c.add("bbb");
        c.add("ccc");

        c.remove("bbb");
        System.out.println(c);

        //判断元素是否包含
        //底层是依赖equals方法进行判断是否存在的
        //如果集合中存储的是自定义对象，如Student，也想通过contains方法来判断是否包含
        // 那么在javabean类中药重写equals方法，也就是在Student类中
        boolean b = c.contains("ccc");
        System.out.println(b);

        //判断是否为空
        boolean b1 = c.isEmpty();
        System.out.println(b1);
        //集合的长度
        int i= c.size();
        System.out.println(i);
    }
}
