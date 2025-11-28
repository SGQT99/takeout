package Set;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class randnamedemo2 {
    public static void main(String[] args) {
        //首先实现7:3的概率问题
        //转换思想，只要有两个标志，得到一个的概率为0.7，另一个为0.3
        ArrayList<Integer> list = new ArrayList<>();
        Collections.addAll(list,1,1,1,1,1,1,1,0,0,0);

        Random rand = new Random();
        int i = rand.nextInt(list.size());
        int gender =  list.get(i);

        ArrayList<String> boys = new ArrayList<>();
        ArrayList<String> girls = new ArrayList<>();

        Collections.addAll(boys,"李强","白老五","沈大才子","黄sir");
        Collections.addAll(girls,"金三脚","霜降","夏至");

        Collections.shuffle(boys);
        Collections.shuffle(girls);

        if (gender==1){
            System.out.println(boys.get(0));
        }else{
            System.out.println(girls.get(0));
        }



    }
}
