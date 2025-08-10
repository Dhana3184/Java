package recursion;

public class Factorial {
	//Factorial using loop
	int loop(int num) {
		int fact=1;
		for(int i=2;i<=num;i++) {
			fact=fact*i;
		}
		return fact;
	}
	//Factorial using recursion
	int rec(int num) {
		if(num==1) {
			return 1;
		}
		return num*rec(num-1);
	}
	public static void main(String[] args) {
		Factorial fac=new Factorial();
		int num=5;
		System.out.println("By loop: "+fac.loop(num));
		System.out.println("By recursion: "+fac.rec(num));
	}
}
