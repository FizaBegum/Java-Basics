import java.util.HashMap;
import java.util.LinkedHashMap;

public class Linkedhashmap {
    public static void main(String[] args) {
        LinkedHashMap<String, String> str= new LinkedHashMap<String,String>();
        str.put("1","Bob");
        str.put("2","stuart");
        str.put("3","Kevin");
        str.put("4","Carl");
        str.put("5","Tim");
        System.out.println(str);
        System.out.println("Siza: "+ str.size());
        System.out.println("Accessing of element: "+ str.get("5"));
        System.out.println("Remove: "+ str.remove("3"));
        System.out.println(str);
    }
}
