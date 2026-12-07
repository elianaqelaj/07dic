package dic072;

import java.util.ArrayList;
import java.util.Scanner;

public class ListaAttori {
	Scanner input = new Scanner(System.in);
	 private ArrayList<String> listaAttori = new ArrayList<>();
	
	public void inserisciAttori() { //  primo metodo dove inseriamo i nomi degli attori 
		System.out.println("Inserisci il nome di un attore/attrice che preferisci (scrivi STOP per terminare):");
		String attore = input.nextLine();
		
			while (!attore.equalsIgnoreCase("stop")) { // scrivere "stop" per interrompere il ciclo while.
				listaAttori.add(attore); // aggiunge l'attore all'arraylist
				attore = input.nextLine();// inserisci un altro nome 
				
			}
	}
	public void stampaLista() {// secondo metodo che stamperà la nostra lista
		System.out.println("Lista degli attori inseriti:");
		 // stampo l'array in forma di elenco
		  for( int i = 0 ; i < listaAttori.size(); i++) {
			 
			 System.out.println("*" + listaAttori.get(i));
		  }
		 System.out.println(); // rigo vuoto
	
	}
}
