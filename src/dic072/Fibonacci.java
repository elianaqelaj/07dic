package dic072;

public class Fibonacci {
	int x = 0;
	int y = 1;
	
	public void mostraSequenza (){
		while ( x <= 100) { // il ciclo si fermerà quando la sequenza raggiunge un numero maggiore o uguale a 100
			
			System.out.println(x + ""); // stampa la sequenza
			
			// calcola i numeri successivi ai numeri iniziali ("0" e "1")
			int z = x + y;
			x = y;
			y = z;
			
		}
			
	}
}
