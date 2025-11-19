package com.codegnan.strings;

import java.util.Scanner;

public class Startcheck {

	public static void main(String[] args) {
		/*Scanner sc = new Scanner(System.in);
		String s1=sc.next();
		String s2=sc.next();
		if(s1.startsWith(s2)) {
			System.out.println("yes");
		}else {
			System.out.println("no");
			
		}*/
		
		Scanner sc=new Scanner(System.in);
		String s1=sc.next();
		String s2=sc.next();
		if(s1.endsWith(s2)) {
			System.out.println("yes");
		}else {
			System.out.println("no");
			
		}
	}

}
