package lista1;

import java.util.Scanner;

public class q6{
	public static void main (String[]args){
		
		Scanner s = new Scanner (System.in);
		
		int opção = 0;
		
		while (opção < 1 || opção > 7) {
			System.out.println ("Escolha um número de 1 a 7:");
			opção = s.nextInt();
			
			if (opção < 1 || opção > 7) {
				System.out.println ("Não existe dia da semana com esse número");
			}
		}
		int dia = 0; {
				if (opção == 2) {
					System.out.println("Segunda-feira");
				}
				if (opção == 3) {
					System.out.println("terça-feira");
				}
				if (opção == 4) {
					System.out.println("quarta-feira");
				}
				if (opção == 5) {
					System.out.println("quinta-feira");
				}
				if (opção == 6) {
					System.out.println("sexta-feira");
				}
				if (opção == 7) {
					System.out.println("sabado");
				}
				if (opção == 1) {
					System.out.println("domingo");
				}
			
				
		}
		
	}
	
}