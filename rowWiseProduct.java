package com.codegnan.javaarrays;

import java.util.Scanner;

public class rowWiseProduct {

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
		//int rowsum=0;
		for(int i=0;i<arr.length;i++) {
			int rowproduct=1;

			for(int j=0;j<arr[i].length;j++) {
				//System.out.print(arr[i][j]+" ");
				rowproduct=rowproduct * arr[i][j];
			}
			System.out.println("sum of row "+(i+1)+" ="+rowproduct);
		}
		

		
		
	}

}
