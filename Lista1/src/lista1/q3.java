package lista1;

import java.util.Scanner;

public class q3 {
	public static void main(String[]args) {
	
		int v1 = 0;
		
		System.out.println("Informe seu saldo médio:");
		Scanner sc = new Scanner(System.in);
	    v1 = sc.nextInt(); 
	    
	 	
	    	if (v1 <= 500) {
	    		System.out.println("Saldo médio:" + v1);
	    		System.out.println("Valor de crédito:" + 0);
	    }
	    	if (v1 >= 501 && v1 <= 1000) {
	    		System.out.println("Saldo médio:" + v1);
	    		System.out.println("Valor de crédito:" + (v1 * 0.3));
	    }
	    	if (v1 >= 1001 && v1 <= 3000) {
	    		System.out.println("Saldo médio:" + v1);
	    		System.out.println("Valor de crédito:" + (v1 * 0.4));
	    }
	    	else {
	    		System.out.println("Saldo médio:" + v1);
	    		System.out.println("Valor de crédito:" + (v1 * 0.5));
	    }
	
    }
	
}