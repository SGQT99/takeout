package IO;

import java.io.*;

public class FileReaderdemo1 {
    public static void main(String[] args) throws IOException {
        File f = new File("a.txt");
        FileWriter fw = new FileWriter(f,true);//打开了续写开关

        fw.write("我是123！");//可以直接写入字符串

        fw.close();


    }
}
