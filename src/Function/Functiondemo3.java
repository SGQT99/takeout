package Function;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Functiondemo3 {
    public static void main(String[] args) {
        ArrayList<String> list =  new ArrayList<>();
        Collections.addAll(list,"张无-15","李四-16","赵仨-30","张八旦-28");

        Student[] arr = list.stream().map(Student::new).toArray(Student[]::new);
        System.out.println(Arrays.toString(arr));
        //[Student{name = 张无, age = 15}, Student{name = 李四, age = 16},
        // Student{name = 赵仨, age = 30}, Student{name = 张八旦, age = 28}]

        ArrayList<Student> students = new ArrayList<>();
        students.add(arr[0]);
        students.add(arr[1]);
        students.add(arr[2]);
        students.add(arr[3]);

        String[] array = students.stream().map(Student::getName).toArray(String[]::new);
        System.out.println(Arrays.toString(array));
    }
}
