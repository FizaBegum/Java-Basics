import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQ {
    public static void main(String[] args) {
        Queue<String> q = new PriorityQueue<>();
        q.offer("fiz");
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
