package collections;
import java.util.Deque;
import java.util.ArrayDeque; // we can use Arraydeque or Linkedlist here
public class Dequecollections {
	public static void main(String[] args) {
		Deque <String> q=new ArrayDeque<>();
		q.add("Dhana");
		q.add("Kavya");
		q.add("Moni");
		q.add("Raghavi");
		System.out.println(q.poll());
		q.addFirst("Saras");
		System.out.println(q);
		System.out.println(q.pollLast());
		System.out.println(q);
		System.out.println(q.isEmpty()); //LL don't have isFull() method
		System.out.println(q.contains("Saras"));
	}
}
