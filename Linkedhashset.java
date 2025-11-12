import java.util.LinkedHashSet;

public class Linkedhashset {
    public static void main(String[] args) {
        LinkedHashSet<String> str= new LinkedHashSet<String>();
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
