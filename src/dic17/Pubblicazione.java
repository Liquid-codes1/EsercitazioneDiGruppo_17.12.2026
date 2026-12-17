package dic17; 

import java.util.Scanner;


public class Pubblicazione 
{
	
	public Pubblicazione (int ricevute, int vendute, double costo, String nome)
	{
		setRicevute(ricevute);
		setVendute(vendute);
		setRese();
		setCosto(costo);
		setGuadagnoSingolo();
		setNome(nome);
		
	}
	
	public Pubblicazione() {}
	
	private int ricevute;
	private int vendute;
	private int rese; //ricevute - vendute;
	private double costo;
	private int aggio;
	private double guadagnoSingolo;
	private String nome;
	
	Scanner inputTesti = new Scanner(System.in);
	Scanner inputNum = new Scanner(System.in);
	
	
	public void setNome(String nome)
	{
		
		boolean riprova = true;
		
		do
		{
		if(nome.length() <= 3)
		{
			System.out.println("");
			System.out.println("Si prega di rispettare le indicazioni fornite!");
			System.out.print("Inserire il nome della pubblicazione che si desidera tracciare (la pubblicazione deve contenere più di 3 caratteri): ");
			nome = inputTesti.nextLine();
		}else
		{
			this.nome = nome;
			riprova = false;
		}
		}while(riprova);
	}
	
	
	public String getNome()
	{
		return nome;
	}
	
	
	public void setRicevute(int ricevute)
	{
		
		boolean riprova = true;
		
		do
		{
			
		if(ricevute <= 0)
		{
			System.out.println("");
			System.out.println("Si prega di rispettare le indicazioni fornite!");
			System.out.print("Inserire la quantità di copie arrivate dal distributore (il numero non può essere uguale o minore di 0): ");
			ricevute = inputNum.nextInt();
		}else
		{
			this.ricevute = ricevute;
			riprova = false;
		}
			
		}while(riprova);
	}
	
	
	public int getRicevute()
	{
		return ricevute;
	}
	
	
	public void setVendute(int vendute)
	{
		boolean riprova = true;
		
		do
		{	
		if(vendute < 0 || vendute > getRicevute())
		{
			System.out.println("");
			System.out.println("Si prega di rispettare le indicazioni fornite!");
			System.out.print("Inserire la quantità di copie della pubblicazione vendute in data odierna (il valore non può essere uguale o minore di 0): ");
			vendute = inputNum.nextInt();
		}else
		{
			this.vendute = vendute;
			riprova = false;
		}
			
		}while(riprova);
	}
	
	
	public int getVendute()
	{
		return vendute;
	}
	
	
	public void setRese()
	{
		this.rese = getRicevute() - getVendute();
	}
	
	public int getRese()
	{
		return rese;
	}
	
	
	public void setAggio(int aggio)
	{
		boolean riprova = true;
		
		do
		{
			if(aggio < 5 || aggio > 20)
			{
				System.out.println("");
				System.out.println("Si prega di rispettare le indicazioni fornite!");
				System.out.print("Inserire l'aggio in numeri interi (non minore di 5 e non maggiore di 20): ");
				aggio = inputNum.nextInt();
			}else
			{
				this.aggio = aggio;
				riprova = false;
			}
		}while(riprova);
	}
	
	
	public void setCosto(double costo)
	{
		boolean riprova = true;
		
		do
		{
		if(costo <= 0)
		{
			System.out.println("");
			System.out.println("Si prega di rispettare le indicazioni fornite!");
			System.out.print("Inserire il costo unitario della pubblicazione che si vuole tracciare(decimali con la virgola, prezzo maggiore di 0): ");
			costo = inputNum.nextDouble();
		}else
		{
			this.costo = costo;
			riprova = false;
		}
			
		}while(riprova);
	}
	
	
	public int getAggio()
	{
		return aggio;
	}
	
	
	
	public double getCosto()
	{
		return costo;
	}
	
	
	public void setGuadagnoSingolo()
	{
		this.guadagnoSingolo = (getCosto()*getAggio())/100;
	}
	
	
	public double getGuadagnoSingolo()
	{
		return guadagnoSingolo;
	}
	
	
	
	
	
}
