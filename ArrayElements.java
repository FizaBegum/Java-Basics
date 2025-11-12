import java.util.ArrayList;

public class ArrayElements{
    public static void main(String[] args) {
        ArrayList<Integer> str= new ArrayList<Integer>();
        str.add(1);
        str.add(2);
        str.add(3);
        str.add(4);
        str.add(5);
        System.out.println("Display:"+ str);
        System.out.println("Size:"+ str.size());
        System.out.println("IsEmpty:"+ str.isEmpty());
        System.out.println("Modify: "+ str.set(1,21));
        System.out.println("Modified: "+ str);
        System.out.println("Remove: "+ str.remove(0));
        System.out.println("Find:"+ str.indexOf(4));
        System.out.println("Removed: "+ str);
        str.clear();
        System.out.println("Clear: "+ str);
        System.out.println("IsEmpty:"+ str.isEmpty());
        System.out.println(("Is present? "+ str.contains(11)));

    }
}