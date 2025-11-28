package IO;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class testdemo2 {
    public static void main(String[] args) throws IOException {
        FileInputStream fis = new FileInputStream("pic.jpg");
        FileOutputStream fos = new FileOutputStream("pic2.jpg");
        int s;
        //加密
        while((s=fis.read())!=-1){
            fos.write(s^100);//这里就实现了一个简单的加密
        }
        fos.close();
        fis.close();
        //解密
        FileInputStream fis1 = new FileInputStream("pic2.jpg");
        FileOutputStream fos1 = new FileOutputStream("pic3.jpg");
        int c;

        while((c=fis1.read())!=-1){
            fos1.write(c^100);//这里就实现相对应的解密
        }
        fos1.close();
        fis1.close();
    }
}
