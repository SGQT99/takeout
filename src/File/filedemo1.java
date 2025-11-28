package File;

import java.io.File;

public class filedemo1 {
    public static void main(String[] args) {
        String str = "D:\\Download\\Work\\JAVA\\JavaSEv2\\test.txt" ;
        File f = new File(str);//变成file对象，可以使用方法对文件进行处理
        System.out.println(f);//D:\Download\Work\JAVA\JavaSEv2\test.txt

        //父路径：除去自己的路径D:\Download\Work\JAVA\JavaSEv2
        //子路径：自己test.txt
        //两个\\是因为其中一个是转义字符
        String parent = "D:\\Download\\Work\\JAVA\\JavaSEv2";
        String child = "test.txt";
        File f1 = new File(parent,child);
        System.out.println(f1);//D:\Download\Work\JAVA\JavaSEv2\test.txt

        //也可以自己拼接，但是不同系统的文件路径分隔符不同，win下是\，linux中是/，所以不建议自己拼,还是用字符方法比较稳妥
        File f2 = new File(parent+"\\"+child);
        System.out.println(f2);//D:\Download\Work\JAVA\JavaSEv2\test.txt

        File parent2 =new File(parent);
        File f3 = new File(parent2,child);
        System.out.println(f3);
    }

}
