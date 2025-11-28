package Set;

import java.util.Comparator;
import java.util.TreeSet;

public class TreeSetdemo1 {
    public static void main(String[] args) {

        student s1 = new student("zhangsan",21);
        student s2 = new student("lisi",22);
        student s3 = new student("wangwu",23);

        TreeSet<student> demo = new TreeSet<>(new Comparator<student>(){
            //o1表示当前要添加的元素，o2表示红黑树中已经存在的元素
            @Override
            public int compare(student o1, student o2) {
                int i = o1.getName().length()-o2.getName().length();
                System.out.println(o1.getName().length());
                System.out.println(o2.getName().length());
                return i==0 ? o1.getAge()-o2.getAge() : i ;
            }
        });

        demo.add(s1);
        demo.add(s2);
        demo.add(s3);

        System.out.println(demo);

    }
}
