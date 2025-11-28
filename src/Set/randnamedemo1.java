package Set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class randnamedemo1 {
    public static void main(String[] args) {
        //随机点名器
        student stu1 = new student("xiaobai",32);
        student stu2 = new student("xiaohei",32);
        student stu3 = new student("xiaohong",32);
        student stu4 = new student("xiaoli",32);

        List<student> students = new ArrayList<>();
        students.add(stu1);
        students.add(stu2);
        students.add(stu3);
        students.add(stu4);

        Collections.shuffle(students);

        int i = new Random().nextInt(students.size());
        System.out.println(students.get(i).getName());
    }
}
