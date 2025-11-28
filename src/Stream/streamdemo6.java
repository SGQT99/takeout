package Stream;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamdemo6 {
    public static void main(String[] args) {
        ArrayList<String> men = new ArrayList<>();
        Collections.addAll(men,"张八旦,18","李兵,26","王丹,23","张大强,27","张狂王,20","王五,30");
        ArrayList<String> women = new ArrayList<>();
        Collections.addAll(women,"张丽,18","杨花,20","杨美丽,26","金三脚,28","赵露,18","杨红,20");

        Stream<String> stream = Stream.concat(men.stream().filter(s -> s.split(",")[0].length() == 3).limit(2)
                , women.stream().filter(s -> s.startsWith("杨")).skip(1));

        //封装成actor需要进行类型转换，map方法
        List<Actor> actors = stream.map(new Function<String, Actor>() {
            @Override
            public Actor apply(String s) {
                Actor actor = new Actor();
                actor.setName(s.split(",")[0]);
                actor.setAge(Integer.valueOf(s.split(",")[1]));
                return actor;
            }
        }).collect(Collectors.toList());
        System.out.println(actors);
        //[Actor{name = 张八旦, age = 18}, Actor{name = 张大强, age = 27}, Actor{name = 杨美丽, age = 26}, Actor{name = 杨红, age = 20}]

    }
}
