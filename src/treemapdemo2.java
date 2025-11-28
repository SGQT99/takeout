import java.util.Comparator;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.function.BiConsumer;

public class treemapdemo2 {
    public static void main(String[] args) {
        //统计字符串中出现的每一个字符出现的次数
        //计数器的弊端：不知道有哪些字符
        //利用map进行统计，值表示次数
        //Hashmap：如果题目中没有要求对结果进行排序
        //Treemap：如果题目中要求了对结果进行排序
        String str = "aaaaabbbbccceed";

        //遍历字符串得到每个字符
        //创建集合,不能在循环中创建啊
        TreeMap<Character, Integer> map = new TreeMap<>();//默认按照键的顺序进行排序
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);//别忘记基础的从字符串中取字符

            if (map.containsKey(c)) {
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }
        System.out.println(map);
        //按照指定的格式进行输出打印
        StringBuilder sb = new StringBuilder();
        map.forEach(new BiConsumer<Character, Integer>() {
            @Override
            public void accept(Character key, Integer value) {
                sb.append(key).append("(").append(value).append(")");
            }
        });
        System.out.println(sb);//a(5)b(4)c(3)d(1)e(2)


    }
}
