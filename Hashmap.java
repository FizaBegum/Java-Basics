import java.util.HashMap;

public class Hashmap {
    public static void main(String[] args) {
        HashMap<Integer, String> hp= new HashMap<Integer,String>();
        hp.put(1,"Bob");
        hp.put(2,"stuart");
        hp.put(3,"Kevin");
        hp.put(4,"Carl");
        System.out.println(hp);
        System.out.println("Siza: "+ hp.size());
        System.out.println("Accessing of element: "+ hp.get(1));
        System.out.println("Remove: "+ hp.remove(3));
        System.out.println(hp);

    }
}
