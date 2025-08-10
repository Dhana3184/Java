package basics;

import java.util.Arrays;

public class Sortingpractice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {12,8,20,5,3,7};
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
					System.out.println(Arrays.toString(arr));
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
