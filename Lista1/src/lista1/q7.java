package lista1;

import java.util.Scanner;

public class q7 {
	public static void main(String[]args) {
	
		int v1;
		
		System.out.println("Digite um número:");
		Scanner sc = new Scanner(System.in);
	     v1 = sc.nextInt(); 
	     
	     if (v1 % 2 == 0) {
	    	 System.out.println("Número par");
	     }
	     else {
	    	 System.out.println("Número impar");
	     }
	}
}