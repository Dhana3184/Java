package basics;
import java.util.Scanner;
public class DiagonalMatrix {

		boolean diagonalCheck(int arr[][]) {
			for(int i=0;i<arr.length;i++) {
				for(int j=0;j<arr[i].length;j++) {
					if((i==j && arr[i][j]!=1) || (i!=j) && arr[i][j]!=0) {
						return false;
					}
				}
			}
			return true;
		}
		public static void main(String[] args) {
			// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int arr[][]= {{1,0,0},
				{0,1,1},
				{0,0,1}
		};
				
				
		DiagonalMatrix dm=new DiagonalMatrix();
		if(dm.diagonalCheck(arr)) {
			System.out.println("Diagonal matrix");
		}else {
			System.out.println("Not a Diagonal matrix");
		}
		sc.close();
	}

}
