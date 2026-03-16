package lista1;

import java.util.Scanner;

public class q9 {
	public static void main(String[]args) {
	
		double v1;
		double v2;
		double v3;
		double v4;
		double v5;
		
		System.out.println("Informe o valor 1:");
		Scanner sc1 = new Scanner(System.in);
	    v1 = sc1.nextDouble(); 
	    
	    System.out.println("Informe o valor 2:");
		Scanner sc2 = new Scanner(System.in);
	    v2 = sc2.nextDouble(); 
	    
	    System.out.println("Informe o valor 3:");
		Scanner sc3 = new Scanner(System.in);
	    v3 = sc3.nextDouble(); 
	    
	    System.out.println("Informe o valor 4:");
		Scanner sc4 = new Scanner(System.in);
	    v4 = sc4.nextDouble(); 
	    
	    System.out.println("Informe o valor 5:");
		Scanner sc5 = new Scanner(System.in);
	    v5 = sc5.nextDouble();
	    
	    double media = 0;
	    
	    media = ((v1 + v2 + v3 + v4 + v5) / 5);
	    
	    System.out.println("Números superiores a média:");

	    if (v1 > media) {
	    	System.out.println(v1);
	    }
	    if (v2 > media) {
	    	System.out.println(v2);
	    }
	    if (v3 > media) {
	    	System.out.println(v3);
	    }
	    if (v4 > media) {
	    	System.out.println(v4);
	    }
	    if (v5 > media) {
	    	System.out.println(v5);
	    }
	}
}