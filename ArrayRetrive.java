import java.util.ArrayList;

public class ArrayRetrive {
    public static void main(String[] args) {
        ArrayList<String> str= new ArrayList<String>();
        str.add("Suvetha");
        str.add("Fiza");
        str.add("Bob");
        System.out.println(str);
        System.out.println("Get element at pos 2: "+ str.get(2));
    }
    
}