package recursion;

public class PrintnumToN {
	void forward(int n) {
		if(n==1) {
			System.out.println(n);
			return;
		}
		forward(n-1);
		System.out.println(n);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrintnumToN p=new PrintnumToN();
		p.forward(5);
	}

}
