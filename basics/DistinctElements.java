package basics;

import java.util.Arrays;

public class DistinctElements {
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
		DistinctElements ds=new DistinctElements();
		int arr[]= {5,7,12,11,10,9,7,12,7,1,1,0,13};
		ds.bubbleSort(arr);
		System.out.println(Arrays.toString(arr));
		int count=0;
		for(int i=0;i<arr.length-1;i++) {
			if(arr[i]!=arr[i+1]) {
				count++;
				System.out.print(arr[i]+" ");
			}
		}
		if(arr[arr.length-1]!=arr[arr.length-2]) {
			count++;
			System.out.print(arr[arr.length-1]);
		}
		System.out.println();
		System.out.println("Number of Distinct Elements are: "+count);
	}

}

