package com.codegnane.patterns;

public class Pattern_09 {

	public static void main(String[] args) {
		int rows = 5;
		//part 1: upper part of the butterfly
		for(int i=1; i<=rows; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print("* ");
			 		}
			//formula: int rows 2*(rows-i)
			for(int j=1; j<=2*(rows-i); j++) {
				System.out.print("  ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		//part 2: lower part of the butterfly
		for(int i=rows; i>=1; i--) {
			for(int j=1; j<=i; j++) {
				System.out.print("*  ");
			}
			for(int j=1; j<=2*(rows-i); j++) {
				System.out.print("  ");
			}
			for(int j=1; j<=i; j++) {
				System.out.print("* ");
			}
		
		
			System.out.println();
		}

	}

}
