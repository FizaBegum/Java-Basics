import java.util.HashSet;

public class Hashset {
    public static void main(String[] args) {
        HashSet<String> str= new HashSet<String>();
        str.add("bob");
        str.add("Kevin");
        str.add("bob");
        str.add("Stuart");
        System.out.println(str);
        System.out.println("Size: "+str.size());
        System.out.println("Remove: "+ str.remove("Kevin"));
        System.out.println("Removed: "+ str);
        System.out.println(("Is present? "+ str.contains("bob")));
    }
}
