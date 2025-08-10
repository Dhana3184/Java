package collections;
import java.util.Map;      
import java.util.HashMap;
public class FreqOfChar {
	public static void main(String[] args) {
		HashMap<Character,Integer> s=new HashMap<>();
		String st="Java is a best programming language";
		for(char ch:st.toCharArray()) {
			s.put(ch, s.getOrDefault(ch,0)+1);
		}
		System.out.println(s);
		System.out.print("Unique characters: ");
        for (HashMap.Entry<Character, Integer> i : s.entrySet()) {
            if (i.getValue() == 1) {
                System.out.print(i.getKey() + " ");
            }

        }
        for (Map.Entry<Character, Integer> entry :s.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
	}
}
