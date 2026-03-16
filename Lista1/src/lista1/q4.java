package lista1;

import java.util.Scanner;

public class q4 {
	public static void main(String[]args) {
	
		int v1 = 0;
		
		System.out.println("Informe sua idade:");
		Scanner sc = new Scanner(System.in);
	    v1 = sc.nextInt(); 
	    
	 	
	    	if (v1 < 16) {
	    		System.out.println("Não eleitor");
	    	}
	    	if (v1 >= 18 && v1 <= 65) {
	    		System.out.println("Eleitor obrigatório");
	    	}
	    	if ((v1 == 16 || v1 == 17) || (v1 > 65)) {
	    		System.out.println("eleitor facultativo");
	    	}
	    }
	
    
}