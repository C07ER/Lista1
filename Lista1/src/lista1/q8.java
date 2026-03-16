package lista1;

import java.util.Scanner;

public class q8 {
	public static void main(String[]args) {
	
		double v1;
		double v2;
		double v3;
		double v4;
		
		System.out.println("Informe o nota 1:");
		Scanner sc1 = new Scanner(System.in);
	    v1 = sc1.nextDouble(); 
	    
	    System.out.println("Informe o nota 2:");
		Scanner sc2 = new Scanner(System.in);
	    v2 = sc2.nextDouble(); 
	    
	    System.out.println("Informe o nota 3:");
		Scanner sc3 = new Scanner(System.in);
	    v3 = sc3.nextDouble(); 
	    
	    System.out.println("Informe o nota 4:");
		Scanner sc4 = new Scanner(System.in);
	    v4 = sc4.nextDouble(); 
	    
	    double media = ((v1 + v2 + v3 + v4) / 4);
	    
	    if (media >= 7) {
	    	System.out.println("Aprovado com média:" + media);
	    }
	    else {
	    	System.out.println("Solicitar nota do exame:");
	    	Scanner sc5 = new Scanner(System.in);
	    	double v5 = sc5.nextDouble();
	    	
	    	double mediaexame = ((media + v5) / 2);
	    	
	    	if (mediaexame >= 5) {
	    		System.out.println("Aprovado em exame com média:" + mediaexame);
	    	}
	    	else {
	    		System.out.println("Reprovado com média:" + mediaexame);
	    		System.out.println("Para ser aprovado a média do exame deve ser maior ou igual a 5");
	    	}
	    }
	}
}