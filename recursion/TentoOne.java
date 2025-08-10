package recursion;

public class TentoOne {
	static void tenToOne(int num,int i) {
		if(i>=0) {
			System.out.println(i);
			tenToOne(num,i-1);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=10;
		tenToOne(num,10);
	}

}
