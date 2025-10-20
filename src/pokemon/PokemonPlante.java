package pokemon;

public class PokemonPlante extends Pokemon{
	public PokemonPlante(String nom) {
		super(nom, TypePokemon.PLANTE);
	}
	
	@Override
	public void attaquer(Pokemon p) {
		this.log("J'attaque "+p.getNom()+" : "+this.getType()+" vs "+p.getType());
		p.subir(this);
		
	}
	
	@Override
	public void subir(Pokemon p) {
		switch (p.getType()) {
		case FEU : {
			this.hp -= (2 * p.getAtk());
			this.log("C'est très efficace !");
			break;
		}
		case EAU : {
			this.hp -= (0.5 * p.getAtk());
			this.log("C'est peu efficace...");
			break;
		}
		case PLANTE : {
			this.hp -= (0.5 * p.getAtk());
			this.log("C'est peu efficace...");
			break;
		}
		default:
			this.hp -= p.getAtk();
			break;
		}

		if (this.hp<0) {
			this.hp = 0;
		}
	}
}
