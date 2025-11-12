import java.util.TreeSet;

public class Treeset {
    public static void main(String[] args) {
        TreeSet<String> str= new TreeSet<String>();
        str.add("bob");
        str.add("Kevin");
        str.add("bob");
        str.add("Stuart");
        System.out.println(str);
        System.out.println("Size: "+str.size());
        System.out.println("Remove: "+ str.remove("Kevin"));
        System.out.println("Removed: "+ str);
        System.out.println(("Is present? "+ str.contains("bob")));
        for(String i:str){
            System.out.println(str);
        }
    }
}
