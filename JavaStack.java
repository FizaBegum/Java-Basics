import java.util.Stack;
public class JavaStack {
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(2);
        s.push(3);
        s.push(4);
        System.out.println("Display:"+s);
        // System.out.println("Pop:"+s.pop());
        // System.out.println("Display:"+s);
        System.out.println("Peek:"+s.peek());
        System.out.println("Display:"+s);
        System.out.println("Search:"+s.search(3));
    }
}
