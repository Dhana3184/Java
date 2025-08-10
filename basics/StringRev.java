package basics;

public class StringRev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st="java is a Programming language";
		String rev="";
		for(int i=st.length()-1;i>=0;i--) {
			rev=rev+st.charAt(i);
		}
		System.out.println(rev);
		String res="";
		//another method
		for(int i=0;i<st.length();i++) {
			char ch=st.charAt(i);
			res=ch+res;
		}
		System.out.println(res);
	}

}
