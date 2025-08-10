package basics;

import java.util.Arrays;

public class RevWord {
	String rev(String st) {
		String res="";
		for(int i=0;i<st.length();i++) {
			char ch=st.charAt(i);
			res=ch+res;
		}
		return res;
	}
	String revWord(String st) {
		String stArr[]=st.split(" ");
		System.out.println(Arrays.toString(stArr));
		String ret="";
		for(String s:stArr) {
			ret+=rev(s)+" ";
		}
		return ret.trim();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st="Java is a Programming Language";
		RevWord r=new RevWord();
		System.out.println(r.revWord(st));
	}

}
