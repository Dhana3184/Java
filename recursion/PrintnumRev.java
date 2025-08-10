package recursion;

public class PrintnumRev {
	void backward(int n) {
		if(n==5) {
			System.out.println(n);
			return;
		}
		backward(n+1);
		System.out.println(n);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrintnumRev rev=new PrintnumRev();
		rev.backward(1);
	}

}
