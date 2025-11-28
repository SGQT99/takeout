package map;
import java.util.HashMap;
import java.util.Set;

public class HashMapdemo {
    public static void main(String[] args) {

        Student student1 = new Student("xiaobai",12);
        Student student2 = new Student("xiaohei",14);
        Student student3 = new Student("xiaoteng",15);

        HashMap<Student, String> hashmap = new HashMap<>();

        hashmap.put(student1,"北京");
        hashmap.put(student2,"上海");
        hashmap.put(student3,"成都");

        Set<Student> students = hashmap.keySet();

        for(Student student : students){
            System.out.println(student.getName()+":"+student.getAge()+":"+hashmap.get(student));
        }

    }
}
