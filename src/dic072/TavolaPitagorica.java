package dic072;

public class TavolaPitagorica {

	public static void main(String[] args) {
			
		
		for (int i = 1; i <= 10; i++) { //ciclo esterno per le righe
			
			 for(int r = 1; r<=10; r++) { // ciclo interno per le colonne
				int prodotto = i*r;
				if(prodotto <10) {
					 System.out.print("   " +prodotto);
				 }else if (prodotto <100) {
					 System.out.print("  " +prodotto);
				 }else {
					 System.out.print(" " +prodotto);
				 }
			 }
			 
			 
			  System.out.println();
		}
	}
}

		

	


