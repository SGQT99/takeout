package map;

public class Student implements Comparable<Student>{
    private String name;
    private int age;

    public Student(){};
    public Student(String name,int age){
        this.name=name;
        this.age=age;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Student{name=" + name + ", age=" + age + "}";
    }

    public int compareTo(Student student) {
        int i = this.getAge()- student.getAge();
        i = i==0 ? this.getName().compareTo(student.getName()): i ;
        return i;
    }
}
