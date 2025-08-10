package basics;

import java.util.Arrays;

public class DuplicateElements {
	void bubbleSort(int arr[]) {
		System.out.println("Bubble Sort:");
		boolean swap=true;
		while(swap) {
			swap=false;
			for(int i=0;i<arr.length-1;i++) {
				if(arr[i]>arr[i+1]) {
					int temp=arr[i];
					arr[i]=arr[i+1];
					arr[i+1]=temp;
					swap=true;
				}
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DuplicateElements de=new DuplicateElements();
		int arr[]= {5,7,12,11,12,11,10,9,7,12,7,1,1,13,0,0,13};
		de.bubbleSort(arr);
		System.out.println(Arrays.toString(arr));
		System.out.println("Duplicate Elements are: ");
		int count=0;
		if(arr[0]==arr[1]){
			System.out.print(arr[0]+" ");
			count++;
		}
		for(int i=1;i<arr.length-1;i++) {
			if((arr[i]==arr[i+1]) && (arr[i]!=arr[i-1])) {
				count++;
				System.out.print(arr[i]+" ");
			}
		}
		System.out.println();
		System.out.println("Number of Duplicate Elements are "+count);
	}

}
