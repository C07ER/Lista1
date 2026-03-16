package lista1;

import java.util.Scanner;

public class q2 {
	public static void main(String[]args) {
	
		int v1 = 0;
		double v2 = 0;
		
		System.out.println("Informe seu peso:");
		Scanner sc = new Scanner(System.in);
	    v1 = sc.nextInt(); 
	    System.out.println("Informe seu Altura:");
	    v2 = sc.nextDouble(); 
	    
	    double imc = 0;
	    
	    imc = v1 / (v2 * v2 ); {
	    	
	    	//System.out.println(imc);
	    	
	    	if (imc < 20) {
	    		System.out.println("Abaixo do peso");
	    	}
	    	if (imc >= 20 && imc < 25) {
	    		System.out.println("Peso Normal");
	    	}
	    	if (imc >= 25 && imc < 30) {
	    		System.out.println("Sobre peso");
	    	}
	    	if (imc >= 30 && imc < 40) {
	    		System.out.println("Obeso");
	    	}
	    	if (imc > 40) {
	    		System.out.println("Obeso mórbito");
	    	}
	    }
	
    }
	
}