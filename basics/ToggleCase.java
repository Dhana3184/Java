package basics;

public class ToggleCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st="Java";
		String res="";
		for(int i=0;i<st.length();i++) {
			char ch=st.charAt(i);
			if(ch>='A' && ch<='Z') {
				ch=(char)(ch+32);
			}else if(ch>='a' && ch<='z'){
				ch=(char)(ch-32);
			}
			res=res+ch;
		}
		System.out.println(res);
	}

}
