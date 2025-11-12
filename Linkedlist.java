import java.util.LinkedList;

public class Linkedlist {
    public static void main(String[] args) {
        LinkedList<String> s= new LinkedList<String>();
        s.add("Potato");
        s.add("Couch");
        s.add("and");
        s.add("jams");
        System.out.println(s);
        s.addFirst("You");
        s.addLast("weirdos");
        System.out.println(s);
        System.out.println(s);
        System.out.println(s.removeFirst());
        System.out.println(s.removeLast());
        System.out.println(s);
    }
}
