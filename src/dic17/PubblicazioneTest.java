package dic17;

import java.util.Scanner;
import java.util.ArrayList;
public class PubblicazioneTest 
{

	public static void main(String[] args) 
	{
		ArrayList<Pubblicazione> lista = new ArrayList<>();
		Scanner inputTesti = new Scanner(System.in);
		Scanner inputNum = new Scanner(System.in);
		boolean ancora = true;
		char scelta;
		double totale = 0.0;
		
		System.out.println("Benvenuto all'edicola JAVITA156");
		System.out.println("");
		
		do
		{
			Pubblicazione nuovaPubblicazione = new Pubblicazione();
			
			System.out.print("Inserire il nome della pubblicazione che si desidera tracciare (la pubblicazione deve contenere più di 3 caratteri): ");
			nuovaPubblicazione.setNome(inputTesti.nextLine());
			System.out.print("Inserire la quantità di copie arrivate dal distributore (il numero non può essere minore di 0): ");
			nuovaPubblicazione.setRicevute(inputNum.nextInt());
			System.out.print("Inserire la quantità di copie della pubblicazione vendute in data odierna (il valore non può essere uguale o minore di 0): ");
			nuovaPubblicazione.setVendute(inputNum.nextInt());
			System.out.print("Inserire il costo unitario della pubblicazione che si vuole tracciare(decimali con la virgola, prezzo maggiore di 0): ");
			nuovaPubblicazione.setCosto(inputNum.nextDouble());
			System.out.print("Inserire l'aggio in numeri interi (non minore di 5 e non maggiore di 20): ");
			nuovaPubblicazione.setAggio(inputNum.nextInt());
			nuovaPubblicazione.setRese();
			nuovaPubblicazione.setGuadagnoSingolo();
			totale += nuovaPubblicazione.getGuadagnoSingolo() * nuovaPubblicazione.getVendute();
			lista.add(nuovaPubblicazione);
			System.out.println("");
			System.out.println(nuovaPubblicazione.getNome() + " aggiunto con successo! Si desidera aggiungere un'altra pubblicazione? Immettere 'Y' per continuare, altrimenti immettere 'N' per stampare resoconto della giornata.");
			scelta = inputTesti.nextLine().toUpperCase().charAt(0);
			
		switch(scelta)
		{
		case 'Y':
			ancora = true;
			break;
		case 'N':
			ancora = false;
				System.out.println("");
				System.out.println("<<<<<<<RIEPILOGO DELLA GIORNATA>>>>>>>");
				System.out.println("");

				
				for(Pubblicazione elemento  : lista)
				{
					System.out.println("<<NOME PUBBLICAZIONE>> -- " +  elemento.getNome());
					System.out.println("<<COPIE RICEVUTE>> -- " +  elemento.getRicevute());
					System.out.println("<<COPIE VENDUTE>> -- " +  elemento.getVendute());
					System.out.println("<<COPIE RESE>> -- " +  elemento.getRese());
					
				
				System.out.println("");
				System.out.println("--------------------------------------------------------------------");
				System.out.println("");
				}
				System.out.println("");
				System.out.println("<<TOTALE DELLA GIORNATA>> -- " + Math.round(100*totale)/100.0 + " euro.");	
			break;
		default:
			System.out.println("");
			System.out.println("Si prega di inserire uno dei due valori indicati");
		}
		}while(ancora);
		
		inputTesti.close();
		inputNum.close();
		System.exit(0);
	}

}
