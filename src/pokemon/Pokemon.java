package pokemon;

import java.util.Random;

public abstract class Pokemon {
	private String nom;
	protected int hp;
	private int atk;
	private int niveau;
	private static int niveauMax = 10;
	private TypePokemon type;
	private static java.util.Random random = new Random();
	
	
	public Pokemon(String nom, TypePokemon type) {
		this.nom = nom;
		niveau = random.nextInt(1,niveauMax+1);
		hp = niveau*2;
		atk = (niveau/2)+1;
		this.type = type;
	}
	
	public String getNom() {
		return nom;
	}
	
	public int getNiveau() {
		return niveau;
	}
	
	public int getHp() {
		return hp;
	}
	
	public int getAtk() {
		return atk;
	}
	
	public TypePokemon getType() {
		return type;
	}
	
	public boolean isKO() {
		if (hp == 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public void soigner() {
		hp = niveau*2;
	}
	
	public abstract void attaquer(Pokemon p);
	
	public abstract void subir(Pokemon p);
	
	@Override
	public String toString() {
		return ("Je m'appelle "+nom+" !\n\tje suis de niveau "+niveau+"\n\tj'ai "+hp+" points de vie \n\tmon attaque de base est "+atk+"\n\tje suis de type "+type);
	}
	
	private String prefixe() {
		return ("[Pokemon "+nom+" ]");
	}
	
	public void log(String msg) {
		System.out.println(prefixe()+" : "+msg);
	}
}
