package IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class testdemo3 {
    public static void main(String[] args) throws IOException {
        //读数据，排序，写数据
        FileInputStream fis = new FileInputStream("a.txt");
        StringBuilder sb = new StringBuilder();

        int ch;
        while((ch=fis.read())!=-1){
            sb.append((char)ch);
        }
        System.out.println(sb);//2-1-9-4-7-8

        //排序
        String str = sb.toString();
        String[] split = str.split("-");

        ArrayList<Integer> list = new ArrayList<>();
        for(String s1 : split){
            list.add(Integer.parseInt(s1));
        }
        Collections.sort(list);
        //写数据
        FileWriter fos = new FileWriter("b.txt");
        for (int i = 0; i < list.size(); i++) {
            if(i==list.size()-1){
                //write传递的参数是整数的时候会查询它所对应的字节码
                fos.write(list.get(i)+"");//这样就是原样写出
            }else{
                fos.write(list.get(i)+"-");
            }//1-2-4-7-8-9
        }
        fos.close();
    }
}
