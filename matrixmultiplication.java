package com.codegnan.javaarrays;

import java.util.Scanner;

public class matrixmultiplication {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Scanner sc = new Scanner(System.in);

		        System.out.println("Enter rows and columns of first matrix (A):");
		        int r1 = sc.nextInt();
		        int c1 = sc.nextInt();

		        System.out.println("Enter rows and columns of second matrix (B):");
		        int r2 = sc.nextInt();
		        int c2 = sc.nextInt();

		        // Check if multiplication is possible
		        if (c1 != r2) {
		            System.out.println("Matrix multiplication not possible! Columns of A must equal rows of B.");
		            sc.close();
		            return;
		        }

		        int[][] A = new int[r1][c1];
		        int[][] B = new int[r2][c2];
		        int[][] C = new int[r1][c2]; // result matrix (r1 × c2)

		        System.out.println("Enter elements of Matrix A:");
		        for (int i = 0; i < r1; i++) {
		            for (int j = 0; j < c1; j++) {
		                A[i][j] = sc.nextInt();
		            }
		        }

		        // Input matrix B
		        System.out.println("Enter elements of Matrix B:");
		        for (int i = 0; i < r2; i++) {
		            for (int j = 0; j < c2; j++) {
		                B[i][j] = sc.nextInt();
		            }
		        }

		        // Multiply matrices
		        for (int i = 0; i < r1; i++) {
		            for (int j = 0; j < c2; j++) {
		                C[i][j] = 0;
		                for (int k = 0; k < c1; k++) {   // or k < r2
		                    C[i][j] += A[i][k] * B[k][j];
		                }
		            }
		        }

		        // Print result
		        System.out.println("Resultant Matrix (A × B):");
		        for (int i = 0; i < r1; i++) {
		            for (int j = 0; j < c2; j++) {
		                System.out.print(C[i][j] + " ");
		            }
		            System.out.println();
		        }

		        sc.close();
		    }
		}

		
		

