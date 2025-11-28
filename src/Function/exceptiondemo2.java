package Function;

import java.util.Scanner;

public class exceptiondemo2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Student student = new Student();

        while (true) {
            try {
                System.out.println("请输入姓名：");
                String name = sc.nextLine();
                System.out.println("请输入年龄：");
                String age = sc.nextLine();
                int ageInt = Integer.parseInt(age);//NumberFormatException


                student.setName(name);//RuntimeException
                student.setAge(ageInt);//RuntimeException
                break;//如果所有的数据都是正确的，跳出循环
            } catch (NumberFormatException e) {
                System.out.println("年龄的格式有误，请输入数字");
                e.printStackTrace();
                continue;
            }catch (RuntimeException e) {
                System.out.println("请检查姓名和年龄的范围");
                e.printStackTrace();
                continue;//可以省略，因为catch后也没有其他的代码操作了
            }
        }


        System.out.println("姓名："+student.getName()+"年龄："+student.getAge());
        
    }
}
