package basics;
import java.util.Scanner;

public class Loop {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int count=2;
		System.out.print(1+" ");
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				count+=1;
				System.out.print(i+" ");
			}	
		}
		System.out.print(n);
		System.out.println();
		System.out.println(count);
		if(count==2) {
			System.out.println(n+" is a prime number");
		}else {
			System.out.println(n+" is not a prime number");
		}
		sc.close();
	}

}
