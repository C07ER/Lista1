package lista1;

import java.util.Scanner;

public class q1 {
	public static void main(String[]args) {
	
		int v1;
		
		System.out.println("Digite um número:");
		Scanner sc = new Scanner(System.in);
	     v1 = sc.nextInt(); 
		
		if (v1 % 10 == 0) {
		System.out.println("é divisivel por 10");	
		}
		
		if (v1 % 5 == 0) {
		System.out.println("é divisivel por 5");
		}
		
		if (v1 % 2 == 0) {
		System.out.println("é divisivel por 2");
	 }
		else {
			System.out.println("Número não é divisível por 10, 5 ou 2");
		}
	
  }
	
}