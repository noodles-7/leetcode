package hot100;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;

public class SumOfTow {
    public static void main(String[] args) {
        method();



    }
    public static void method(){
        String key = new String("adad");

        char[] charArray = key.toCharArray();
        Arrays.sort(charArray);
        String key1 = String.valueOf(charArray);
        System.out.println(key1);

    }
}
