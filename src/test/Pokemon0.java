package test;

import java.util.Random;

public class Pokemon0 {
	private String nom;
	private int niveau;
	private int hp;
	private int atk;
	
	public Pokemon0(String nom) {
		this.nom = nom;
		Random rand = new Random();
		niveau = rand.nextInt(1,11);
		hp = niveau*2;
		atk = (niveau/2)+1;
	}
	
	public String getNom() {
		return nom;
	}
	
	public double getNiveau() {
		return niveau;
	}
	
	public double getHp() {
		return hp;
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
	
	public void attaquer(Pokemon0 p) {
		p.hp -= this.atk;
	}
	
	@Override
	public String toString() {
		return ("Je m'appelle "+nom+" !\n\tje suis de niveau "+niveau+"\n\tj'ai "+hp+" points de vie \n\tmon attaque de base est "+atk+"\n\r");
	}
	
	public void log(String msg) {
		System.out.println("[Pokemon "+nom+" ] : "+msg);
	}
}
