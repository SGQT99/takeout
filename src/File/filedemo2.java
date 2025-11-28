package File;

import java.io.File;
import java.nio.file.Path;

public class filedemo2 {
    public static void main(String[] args) {
        File f1 = new File("D:\\Download\\Work\\JAVA\\test");

        findFile(f1);

    }

    public static void findFile(File f){
        if(f.isDirectory()){
            File[] files = f.listFiles();
            for(File file:files){
                if(file.isFile()&&file.getName().endsWith(".txt")){
                    System.out.println(file);
                }else if(file.isDirectory()){
                    findFile(file);
                }
            }
        }
    }
}
