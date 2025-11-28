package Function;

import org.w3c.dom.ls.LSOutput;

public class exceptiondemo1 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6};

        try {
            System.out.println(arr[10]);
        } catch (ArrayIndexOutOfBoundsException e) {
//            String message = e.getMessage();
//            System.out.println(message);//Index 10 out of bounds for length 6

//            String str = e.toString();
//            System.out.println(str);
            //java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 6

            e.printStackTrace();
            //java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 6
            //	at Function.exceptiondemo1.main(exceptiondemo1.java:10)
            //仅仅是打印信息，红色字体，包含了getMessage和toString的信息，所以这个方法最常用

        }
    }


}
