import java.util.ArrayList;

public class Arraylist {
    public static void main(String[] args) {
        ArrayList<String> str= new ArrayList<String>();
        str.add("Suvetha");
        str.add("Fiza");
        str.add("Bob");
        System.out.println(str);
        System.out.println("Get element at pos 2: "+ str.get(2));
        System.out.println("Modify: "+ str.set(1,"Stuart"));
        System.out.println("Modified: "+ str);
        System.out.println("Remove: "+ str.remove(0));
        System.out.println("Removed: "+ str);
        System.out.println("Size :"+ str.size());
    }
}
