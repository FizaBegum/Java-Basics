import java.util.LinkedList;
import java.util.Queue;

public class JavaQueue {
    public static void main(String[] args) {
        Queue<String> q = new LinkedList<>();
        q.offer("fiza");
        q.offer("suv");
        q.offer("abc");
        System.out.println(q);
        System.out.println(q.size());
        System.out.println(q.poll()); //remove head element
        System.out.println(q);
        System.out.println(q.peek()); // retrive the head element
        System.out.println(q);
        System.out.println(q.isEmpty());


    }
}
