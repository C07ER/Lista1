package lista1;

import java.util.Scanner;

public class q10 {
	public static void main(String[]args) {
	
		int v1;
		
		System.out.println("Digite o peso total dos peixes em quilos:");
		Scanner sc = new Scanner(System.in);
	    v1 = sc.nextInt(); 
	     
	     if (v1 <= 500) {
	    	 System.out.println("Náo há multa por excedente de peso");
	     }
	     if (v1 >= 501) {
	    	 int multa = ((v1 - 500) * 4);
	    	 System.out.println("Multa total a pagar:" + multa);
	     }
	}
}