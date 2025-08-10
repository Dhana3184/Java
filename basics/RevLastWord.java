package basics;

import java.util.Arrays;

public class RevLastWord {
	String revWord(String st) {
		String res="";
		for(int i=0;i<st.length();i++) {
			char ch=st.charAt(i);
			res=ch+res;
		}
		return res;
	}
	String lastWord(String st) {
		int i;
		char ch;
		char chArr[]=st.toCharArray();
		for(i=chArr.length-1;i>=0;i--) {
			ch=chArr[i];
			if(ch==' ') {
				break;
			}
		}
		if (i == -1) {
            // The whole string is one word, just reverse all
            return revWord(st);
        }
		 String s = st.substring(0, i + 1) + revWord(st.substring(i + 1));
	     return s;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String st="Java is a Programming Language";
		RevLastWord rev=new RevLastWord();
		System.out.println(rev.revWord(st));
		System.out.println(rev.lastWord(st));
	}

}
