import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Sublist {
    public static void main(String[] args) {
    ArrayList<Integer> a = new ArrayList<Integer>();
    
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.add(5);
        System.out.println("Display a:"+ a);
        List <Integer>b=a.subList(1,4);
        System.out.println("Sublist a:"+ b);
        Collections.reverse(a);
        System.out.println("Reverse a:"+ a);
        System.out.println("Max:"+Collections.max(a));
        System.out.println("Min:"+Collections.min(a));
        




    }
}
