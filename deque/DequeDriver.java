package deque;

public class DequeDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CircularDeque cq=new CircularDeque();
		cq.add("Dhana");
		cq.add("Kavya");
		cq.addFirst("Sudha");
		cq.addFirst("Surya");
		cq.add("Saras");
		cq.add("Moni");
		String data=cq.poll();
		System.out.println((data==null)?"Underflow":data);
		data=cq.pollLast();
		System.out.println((data==null)?"Underflow":data);
		data=cq.pollLast();
		System.out.println((data==null)?"Underflow":data);
		data=cq.pollLast();
		System.out.println((data==null)?"Underflow":data);
		data=cq.pollLast();
		System.out.println((data==null)?"Underflow":data);
		data=cq.pollLast();
		System.out.println((data==null)?"Underflow":data);
	}

}
