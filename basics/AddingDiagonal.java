package basics;

import java.util.Scanner;

public class AddingDiagonal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int row=sc.nextInt();
		int col=sc.nextInt();
		int arr1[][]=new int[row][col];
		int sum=0;
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				arr1[i][j]=sc.nextInt();
			}
		}
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.print(arr1[i][j]+" ");
			}
			System.out.println();
		}
		for(int i=0;i<row;i++) {
				sum=sum+arr1[i][i];
		}
		System.out.println(sum);
		sc.close();
	}

}
