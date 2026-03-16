package lista1;

import java.util.Scanner;

public class q5{
	public static void main (String[]args){
		
		Scanner s = new Scanner (System.in);
		System.out.println("Escolha o prato:");
		
		int opção = 0;
		
		while (opção < 1 || opção > 4) {
			System.out.println ("Escolha seu prato: [1] Vegetariano [2] Peixe [3] Frango [4] Carne");
			opção = s.nextInt();
			
			if (opção < 1 || opção > 4) {
				System.out.println ("Não sabe ler?");
			}
		}
		int prato = 0; {
				if (opção == 1) {
					prato = (180);
				}
				if (opção == 2) {
					prato = (230);
				}
				if (opção == 3) {
					prato = (250);
				}
				if (opção == 3) {
					prato = (350);
				}
				
			int opção2 = 0;
				
				while (opção2 < 1 || opção2 > 4) {
					System.out.println ("Escolha sua sobremesa: [1] Abacaxi [2] Sorvete diet [3] Mouse diet [4] Mouse Chocolate");
					opção2 = s.nextInt();
					
					if (opção2 < 1 || opção2 > 4) {
						System.out.println ("Não sabe ler?");
					}
				}
				int sobremesa = 0;{
						if (opção == 1) {
							sobremesa = (75);
						}
						if (opção == 2) {
							sobremesa = (110);
						}
						if (opção == 3) {
							sobremesa = (170);
						}
						if (opção == 3) {
							sobremesa = (200);
						}
						
					int opção3 = 0;
						
						while (opção3 < 1 || opção3 > 4) {
							System.out.println ("Escolha sua sobremesa: [1] Chá [2] Suco de laranja [3] Suco de melão [4] Refrigerante diet");
							opção3 = s.nextInt();
							
							if (opção3 < 1 || opção3 > 4) {
								System.out.println ("Não sabe ler?");
							}
						}
						int bebida = 0;{
								if (opção == 1) {
									bebida = (20);
								}
								if (opção == 2) {
									bebida = (70);
								}
								if (opção == 3) {
									bebida = (100);
								}
								if (opção == 3) {
									bebida = (65);
								}
						System.out.println(prato + sobremesa + bebida + " cal");
			   }
				
		    }
				
		}
		
	}
	
}