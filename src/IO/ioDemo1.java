package IO;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class ioDemo1 {
    public static void main(String[] args) throws IOException {
        //创建对象
        FileOutputStream fos = new FileOutputStream("D:\\Download\\Work\\JAVA\\test\\aa.txt",true);
        //传递第二个参数为true，就不会清空原文件，会进行续写
        //写数据，write方法，字符串转字节
        String str = "nihao";
        byte[] bytes1 = str.getBytes();//一种写字符串的方法
        fos.write(bytes1);
        //换行
        //Windows：\r\n
        //Linux : \n
        //Mac：\r
        String wrap = "\r\n";//换行符,可以实现换行
        fos.write(wrap.getBytes());

        String str1 = "kaixinmeiyitian";
        fos.write(str1.getBytes());
        fos.close();//关闭资源，这很重要啊
    }
}