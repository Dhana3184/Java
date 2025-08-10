package collections;
import java.util.HashSet;
public class SetPractice {
	public static void main(String[] args) {
		HashSet<String> s=new HashSet<>();
		s.add("Dhana");
		s.add("Dhana");
		s.add("Kavya");
		s.add("Saras");
		s.add("Kavya");
		s.add("Dhana");
		System.out.println(s); //set won't allow duplicates and it doesn't maintain order
		System.out.println(s.remove("Saras"));
		System.out.println(s);
		
	}
}
