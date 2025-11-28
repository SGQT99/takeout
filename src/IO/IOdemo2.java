package IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class IOdemo2 {
    public static void main(String[] args){
        FileInputStream fis = null;
        FileOutputStream fos = null;//先赋值再使用
        try {
            fis = new FileInputStream("D:\\Download\\Work\\JAVA\\test\\aa.txt");//要读取的文件
            fos = new FileOutputStream("a.txt");//要复制到的文件路径
            byte[] b = new byte[10];
            int len ;
            while ((len = fis.read(b)) != -1) {
                fos.write(b,0,len);
            }
        }catch (IOException e){
            e.printStackTrace();
        }finally {
            if(fos!=null){//需要进行非空判断，否则，会有空的连接释放的异常出现
                try {
                    fos.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
           if(fis!=null){
               try {
                   fis.close();//先创建的后释放
               } catch (IOException e) {
                   e.printStackTrace();
               }
           }

        }
    }
}
