package Function;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Function;

public class Functiondemo2 {
    public static void main(String[] args) {
        ArrayList<String> list =  new ArrayList<>();
        Collections.addAll(list,"张无-15","李四-16","赵仨-30","张八旦-28");

        //回忆，利用抽象方法去实现，转换为Student
        list.stream().map(new Function<String, Student>() {
            @Override
            public Student apply(String s) {
                Student student = new Student();
                student.setName(s.split("-")[0]);
                student.setAge(Integer.parseInt(s.split("-")[1]));
                return student;
            }
        }).forEach(s-> System.out.println(s));

        System.out.println("====================");

        //引用构造方法
        list.stream().map(Student::new).forEach(s-> System.out.println(s));

    }
}
