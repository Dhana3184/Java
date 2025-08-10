package basics;
import java.util.Scanner;
public class CheckSameRow {
	boolean keyBoard(String st) {
		 String[] stArr={"QWERTYUIOPqwertyuiop",
				"ASDFGHJKLasdfghjkl",
				"ZXCVBNMzxcvbnm"};
		 char ch=st.charAt(0);
		 int ind=-1;
		 for(int i=0;i<stArr.length;i++) {
			 if(stArr[i].indexOf(ch)>=0) {
				 ind=i;
				 break;
			 }
		 }
		 for(int i=1;i<st.length();i++) {
			 ch=st.charAt(i);
			 if(stArr[ind].indexOf(ch)<0) {
				 return false;
	 		 }
		 }
		 return true;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		String st=sc.nextLine();
		CheckSameRow r=new CheckSameRow();
		if(r.keyBoard(st)) {
			System.out.println("same row");
		}else {
		 	System.out.println("not in same row");
		}
		
	}

}
