package basics;

import java.util.Arrays;

public class UniqueElements {
	void bubbleSort(int arr[]) {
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
		int arr[]= {5,7,12,11,10,9,7,12,7,1,1,13,0};
		UniqueElements ue=new UniqueElements();
		ue.bubbleSort(arr);
		System.out.println(Arrays.toString(arr));
		if(arr[0]!=arr[1]) {
			System.out.print(arr[0]+" ");
		}
		for(int i=1;i<arr.length-1;i++) {
			if((arr[i]!=arr[i+1]) && (arr[i]!=arr[i-1])) {
				System.out.print(arr[i]+" ");
			}
		}
		if(arr[arr.length-1]!=arr[arr.length-2]) {
			System.out.print(arr[arr.length-1]);
		}
	}

}
