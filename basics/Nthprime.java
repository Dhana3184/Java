package basics;
import java.util.Scanner;
public class Nthprime {
	static boolean isPrime(int num){
		for(int i=2;i<=num/2;i++) {
			if(num%i==0) {
				return false;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int num=2;
		while(n!=0) {
			if(isPrime(num)) {
				n--;
			}
			num++;
		}
		System.out.println(--num);
		sc.close();
	}

}
