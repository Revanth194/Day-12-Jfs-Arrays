package com.codegnan.javaarrays;

import java.util.Scanner;

public class additionOfMatrices {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the size of the rows");
		int row=sc.nextInt();
		
		System.out.println("enter the size of the column");
		int col=sc.nextInt();
		int[][] arr1=new int[row][col];
		int[][] arr2=new int[row][col];
		int[][] res=new int[row][col];
		
		System.out.println("enter the matrix 1 ");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				arr1[i][j]=sc.nextInt();
			}
		}
		
		System.out.println("enter the matrix 2 ");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				arr2[i][j]=sc.nextInt();
			}
		}
		
		//System.out.println("sum of the two matrices ");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				res[i][j]=arr1[i][j]+arr2[i][j];
				
			}
		}
		System.out.println("sum of the two matrices ");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.print(res[i][j]+" ");		
	}
			System.out.println();

}
}
}