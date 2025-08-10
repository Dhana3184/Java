package basics;
import java.util.Arrays;

public class Maxrepeated {
	public static void main(String[] args) {
		int num=592129;
		int[] arr=new int[10];
		while(num!=0) {
			int rem=num%10;
			arr[rem]++;
			num=num/10;
		}
		System.out.println(Arrays.toString(arr));
		int max=arr[0];
		int ind=0;
		for(int i=1;i<arr.length;i++) {
			if(max<=arr[i]) {
				max=arr[i];
				ind=i;
			}
		}
		System.out.println(ind+" occurred "+max+" times.");
		System.out.println("Value occured "+max+" times are ");
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==max) {
				System.out.println(i);
			}
		}
	}
}
