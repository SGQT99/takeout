package map;

import java.util.*;

public class HashMapdemo2 {
    public static void main(String[] args) {

        String[] arr = {"A","B","C","D"};

        //创建投票结果的集合
        ArrayList<String> list = new ArrayList<>();
        Random random = new Random();
        for (int i = 0; i < 80; i++) {
            int i1 = random.nextInt(arr.length);
            list.add(arr[i1]);
        }

        //统计的结果比较多，不适合用计数器
        HashMap<String,Integer> hashmap = new HashMap<>();
        for(String s :list){
            if(hashmap.containsKey(s)){
                hashmap.put(s,hashmap.get(s)+1);
            }else{
                hashmap.put(s,1);
            }
        }

        Set<String> keys = hashmap.keySet();
        for(String key : keys){
            System.out.println(key+":"+hashmap.get(key));
        }

        int max = 0;
        Set<Map.Entry<String, Integer>> entrySet = hashmap.entrySet();
        for(Map.Entry<String, Integer> entry : entrySet){
            if(entry.getValue()>max){
                max = entry.getValue();
            }
        }
        System.out.println(max);

        for(String key : keys){

            if(hashmap.get(key)==max){
                System.out.println("投票人数最多的类型是："+ key);
            }
        }

    }
}
