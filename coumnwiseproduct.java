package com.codegnan.javaarrays;

import java.util.Scanner;

public class coumnwiseproduct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter the size of the rows");
		int row=sc.nextInt();
		
		System.out.println("enter the size of the column");
		int col=sc.nextInt();
		int[][] arr=new int[row][col];
		System.out.println("enter the array");
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				arr[i][j]=sc.nextInt();
			}
		}
		//int columnsum=0;
		for(int i=0;i<col;i++) {
			int columnproduct=1;

			for(int j=0;j<row;j++) {
				//System.out.print(arr[i][j]+" ");
				columnproduct*=arr[j][i];
			}
			System.out.println("product of column "+(i+1)+" ="+columnproduct);
		}
		
	}

}
