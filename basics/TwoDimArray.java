package basics;

public class TwoDimArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3},
				{2,3,4,5,6},
				{5,6,3,2,8,9}};
		System.out.println(arr.length);//Returns number of rows
		System.out.println(arr[1].length);//Returns the length of second row(which is in 1st index)		
		for(int row=0;row<arr.length;row++) {
			for(int col=0;col<arr[row].length;col++) {
				System.out.print(arr[row][col]+" ");
			}
			System.out.println();
		}
	}

}
