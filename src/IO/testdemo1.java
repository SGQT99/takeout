package IO;

import java.io.*;

public class testdemo1 {
    public static void main(String[] args) throws IOException {
        File f = new File("D:\\Download\\Work\\JAVA\\test");
        File dest = new File("D:\\Download\\Work\\JAVA\\copy");

        copyFile(f,dest);
    }

    public static void copyFile(File source,File dest) throws IOException {
        dest.mkdirs();//创建要拷贝的路径
    //1.进入数据源 2.遍历数组 3.如果是文件，拷贝 4.如果是文件夹，递归
        File[] files = source.listFiles();

        for(File f:files){
            if(f.isFile()){
               FileInputStream fis = new FileInputStream(f);
               FileOutputStream fos = new FileOutputStream(new File(dest,f.getName()));
               //这里写入的文件路径需要注意了，传入的参数可以是一个文件，那么就是父级路径也就是传进来的dest，再加上文件名子级路径
                //后面的代码就是拷贝的过程了
               byte[] b = new byte[10];
               int len;
               while((len=fis.read(b))!=-1){
                   fos.write(b,0,len);
               }
                fos.close();
                fis.close();//记得关闭资源
            }else{
                copyFile(f,new File(dest,f.getName()));
                //递归的参数也是需要注意的，需要拷贝的文件就是现在遍历到的file，第一个参数
                // 第二个参数是需要拷贝的位置，现在位置已经需要进一级文件夹，也就是父级路径，再加上现在文件夹的子级路径
            }
        }

    }
}
