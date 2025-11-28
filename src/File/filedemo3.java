package File;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Stream;

public class filedemo3 {
    public static void main(String[] args) {
        File f = new File("D:\\Download\\Work\\JAVA\\test");

        ArrayList<File> list = countFile(f);
        System.out.println(list);

        HashMap<String,Integer> map = new HashMap<>();
        for(File s: list) {
            String name = s.getName();
            String[] type = name.split("\\.");


            if(type.length>=2){
                String endName = type[type.length-1];//最大索引的字符串才是文件后缀名
                if (map.containsKey(endName)) {
                    map.put(endName, map.get(endName) + 1);
                } else {
                    map.put(endName, 1);
                }
            }
        }
        Set<String> key = map.keySet();
        for(String s: key){
            System.out.println(s+":"+map.get(s));
        }


    }

    public static ArrayList<File> countFile(File f){
        File[] files = f.listFiles();
        ArrayList<File> list = new ArrayList<>();
        for (File file : files) {
            if(file.isDirectory()){
                countFile(file);
            }else{
                list.add(file);
            }
        }
        return list;
    }
}
