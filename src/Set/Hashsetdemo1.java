package Set;



public class Hashsetdemo1 {
    public static void main(String[] args) {
        student s1 = new student("张三",21);
        student s2 = new student("张三",21);

        //如果没有重写hashCode
        System.out.println(s1.hashCode());//603742814
        System.out.println(s2.hashCode());//1067040082
        //重写之后，24022541


    }
}
