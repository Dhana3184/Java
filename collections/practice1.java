package collections;
import java.util.Vector;
public class practice1 {
public static void main(String[] args) {
	Vector<Integer> v=new Vector<>(5,3);
	System.out.println(v.capacity());
	System.out.println(v.size());
	v.add(10);
	v.add(20);
	v.add(30);
	v.add(40);
	v.add(50);
	v.add(10);
	v.add(20);
	v.add(30);
	v.add(40);
	v.add(30);
	v.add(40);
	v.add(50);
	System.out.println(v.capacity());
	System.out.println(v.size());
	System.out.println(v.get(1));
 }
}
