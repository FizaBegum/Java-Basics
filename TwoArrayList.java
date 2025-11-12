import java.util.ArrayList;
public class TwoArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<Integer>();
        ArrayList<Integer> b = new ArrayList<Integer>();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);
        a.add(5);
        System.out.println("Display a:"+ a);
        b.add(6);
        b.add(7);
        b.add(8);
        b.add(9);
        b.add(10);
        System.out.println("Display b:"+ b);
        System.out.println("isEqual:"+ a.equals(b));
        a.addAll(b);
        System.out.println("Concat:" + a);
    }
}
