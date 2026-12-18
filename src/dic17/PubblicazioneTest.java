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
		int modifica;
		double totale = 0.0;
		
		System.out.println("Benvenuto all'edicola JAVITA156");
		System.out.println("");
		boolean ret = true;
		
		do
		{
			ret = true;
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
			System.out.println(nuovaPubblicazione.getNome() + " aggiunto con successo! Si desidera aggiungere un'altra pubblicazione? Immettere 'Y' per continuare, immettere 'N' per stampare resoconto della giornata o immettere 'M' per modificare le pubblicazioni inserite.");
			scelta = inputTesti.nextLine().toUpperCase().charAt(0);
			
		switch(scelta)
		{
		case 'Y':
			ancora = true;
			ret = false;
			break;
		case 'M':
			ancora = true;
			System.out.println("Per modificare un singolo campo inserire (1), per rimuovere la pubblicazione inserire (2), inserire qualsiasi altro valore per uscire dal programma: ");
			modifica = inputNum.nextInt();
			switch(modifica)
			{
			case 1:
				System.out.println("Ecco la stampa dei titoli delle pubblicazioni inserite fino ad ora: ");
				int indice = 0;
				for(Pubblicazione elemento  : lista)
				{
					System.out.println(indice + ". " +  elemento.getNome());
					indice++;
				}
				
				System.out.println("Inserire il numero corrispondete alla pubblicazione: ");
				int opzione = inputNum.nextInt();
				
				for(int i=0; i < lista.size();i++)
				{
					if(i == opzione)
					{
						System.out.println("Cosa vuoi modificare della pubblicazione: " + lista.get(i).getNome() + "?");
						System.out.println("1) Titolo (attuale: " + lista.get(i).getNome() + "):");
						System.out.println("2) Quantità ricevute (attuale: " + lista.get(i).getRicevute() + "):");
						System.out.println("3) Quantità vendute (attuale: " + lista.get(i).getVendute() + "):");
						System.out.println("4) Costo del singolo volume (attuale: " + lista.get(i).getCosto() + "):");
						System.out.println("5) Aggio (attuale: " + lista.get(i).getAggio() + "):");
						System.out.println("6) Annulla");
						
						int metodo = inputNum.nextInt();
						switch(metodo)
						{
						case 1:
							System.out.print("Inserisci il nuovo titolo: ");
							String nome = inputTesti.nextLine();
							lista.get(i).setNome(nome);
							System.out.println("Titolo modificato con successo! Nuovo nome = " + lista.get(i).getNome());
							break;
						case 2:
							System.out.print("Inserire quantità di volumi ricevuti: ");
							int ric = inputNum.nextInt();
							lista.get(i).setRicevute(ric);
							System.out.println("Quantità ricevuta modificata con successo! Nuova quantità = " + lista.get(i).getRicevute());
							break;
						case 3:
							System.out.print("Inserire quantità di volumi venduti: ");
							int ven = inputNum.nextInt();
							lista.get(i).setVendute(ven);
							System.out.println("Quantità vendute modificata con successo! Nuova quantità = " + lista.get(i).getVendute());
							break;
						case 4:
							System.out.print("Inserire il costo del singolo volume: ");
							double cos = inputNum.nextDouble();
							lista.get(i).setCosto(cos);
							System.out.println("Prezzo unitario aggiornato! Nuovo prezzo unitario= " + lista.get(i).getCosto());
							break;
						case 5:
							System.out.print("Inserire il nuovo aggio: ");
							int agg = inputNum.nextInt();
							lista.get(i).setAggio(agg);
							System.out.println("Aggio aggiornato con successo! Nuovo aggio= " + lista.get(i).getAggio());
							break;
						case 6:
							System.out.print("Operazione annullata con successo!");
							break;
						default:
							break;
						}
						
						lista.get(i).setGuadagnoSingolo();
						totale += lista.get(i).getGuadagnoSingolo() * lista.get(i).getVendute();
						break;
					}
				}
				ret = true;
				
				break;
			case 2:
				ret = true;
				System.out.println("Inserisci il titolo della pubblicazione da rimuovere: ");
				String titolo = inputTesti.nextLine();
				for(Pubblicazione elemento : lista)
				{
					if(elemento.getNome().equals(titolo) && elemento.getRese()==0)
					{
						lista.remove(elemento);
						break;
					}
				}
				System.out.println("Pubblicazione rimossa");
				break;
				default:
					ret = false;
					System.out.println("Ritorno all'immissione di una nuova pubblicazione!");
					break;
			}
		case 'N':
			ancora = false;
			ret = false;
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
		}while(ret);
		}while(ancora);
		
		inputTesti.close();
		inputNum.close();
		System.exit(0);
	}

}
