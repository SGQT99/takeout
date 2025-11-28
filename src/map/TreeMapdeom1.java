package map;

import java.util.TreeMap;

public class TreeMapdeom1 {
    public static void main(String[] args) {
        Student student1 = new Student("xiaoteng",40);
        Student student2 = new Student("xiaowang",23);
        Student student3 = new Student("xiaobai",32);
        Student student4 = new Student("xiaohuang",33);

        TreeMap<Student,String> treeMap = new TreeMap<>();

        treeMap.put(student1,"内蒙古");
        treeMap.put(student2, "山东");
        treeMap.put(student3,"北京");
        treeMap.put(student4,"东北");

        System.out.println(treeMap);


    }
}
