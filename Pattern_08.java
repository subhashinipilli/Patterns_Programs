package com.codegnane.patterns;

public class Pattern_08{

	public static void main(String[] args) {
	int rows = 5;
	//part-1 upper part of the diamond
	for(int i=1; i<=rows; i++) {//outer loop for rows(1 to rows)
		// inner loop1: print leading spaces
		for(int j=1; j<=rows-i; j++) {
			System.out.print("  ");// 2 spaces
			}
		//inner loop2:print stars
		for(int k=1; k<=2*i-1;k++) {
			System.out.print("* ");
		}
		System.out.println();//space following by stars
		}
		//part2:lower part of the diamond
		for(int i=rows-1; i>=1; i--) {
			// inner loop1: print leading spaces
			for(int j=1; j<=rows-i; j++) {
				System.out.print("  ");
			}
			//inner for loop2:print the stars
			for(int k=1; k<=2*i-1; k++) {
				System.out.print("* ");
				
			}
			System.out.println();
		}
	}

	}


