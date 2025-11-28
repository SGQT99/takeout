package IO;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;

public class IOdemo3 {
    public static void main(String[] args) throws UnsupportedEncodingException {
        //编码
        String str = "你好啊";
        byte[] bytes = str.getBytes();
        System.out.println(Arrays.toString(bytes));
        //[-28, -67, -96, -27, -91, -67, -27, -107, -118]
        //一个汉字三个字节
        byte[] bytes1 = str.getBytes("GBK");//使用特定的方法进行编码
        System.out.println(Arrays.toString(bytes1));
        //[-60, -29, -70, -61, -80, -95]
        //一个汉字两个字节

        //解码
        String uncode1 = new String(bytes);
        System.out.println(uncode1);//你好啊
        String uncode2 = new String(bytes1,"GBK");//使用特定的方法进行解码
        //注意编解码要相对应
        System.out.println(uncode2);//你好啊
    }
}
