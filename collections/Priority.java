package collections;
import java.util.Queue;
import java.util.PriorityQueue;
public class Priority {
	public static void main(String[] args) {
		PriorityQueue <String> pq=new PriorityQueue<>();
		pq.add("Kavya");
		pq.add("Moni");
		pq.add("Dhana");
		pq.add("Abi");
		pq.add("Raghavi");
		System.out.println(pq.poll()); //poll will be in alphabetical order(priority)
	}
}
