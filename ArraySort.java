import java.util.ArrayList;
import java.util.Collections;
public class ArraySort {
    public static void main(String[] args) {
        ArrayList<Integer> str = new ArrayList<Integer>();
        str.add(1);
        str.add(7);
        str.add(8);
        str.add(6);
        str.add(5);
        Collections.sort(str);
        System.out.println("Display:"+ str);
        System.out.println("Get:"+ str.get(2));
    }
}
