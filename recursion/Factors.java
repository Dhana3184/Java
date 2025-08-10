package recursion;

public class Factors {
	static void factors(int num,int i) {
		if(i<=num) {
			if(num%i==0) {
				System.out.print(i+" ");
			}
			factors(num,i+1);
		}
	}
	public static void main(String[] args) {
		int num=6;
		factors(num,1);
	}
}
