import java.util.ArrayList;

public class AddElement{
    public static void main(String[] args) {
        ArrayList<String> str= new ArrayList<String>();
        str.add("abc");
        str.add("efg");
        str.add("hij");
        str.add("klm");
        str.add("nop");
        System.out.println("Display:"+ str);
        System.out.println("Modify: "+ str.set(1,"Stuart"));
        System.out.println("Modified: "+ str);
    }
}