package Set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class randnamedemo3 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Collections.addAll(list,"李强","白老五","沈大才子","黄sir","金三脚","霜降","夏至");
        Collections.shuffle(list);

        for (int j = 0; j < 10; j++) {
            //创建一个临时的集合，存储被点到的名字
            ArrayList<String> list2 = new ArrayList<>();

            //int count = list.size();
            Scanner sc = new Scanner(System.in);

            while(list.size()>0){
                System.out.println("1:随机点名，0：跳过本次点名，其他数字：结束点名");
                int flag = sc.nextInt();
                if(flag==0){
                    break;
                }else if(flag==1){
                String name = list.remove(0);
                list2.add(name);
                System.out.println(name);}else{
                    System.out.println("点名结束");
                    System.exit(0);//程序正常结束
                }
            }

            list.addAll(list2);//恢复点名集合，准备下一轮的点名
            list2.clear();
        }


    }
}
