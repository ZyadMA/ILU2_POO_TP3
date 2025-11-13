package produit;

import personnages.Gaulois;

public class Sanglier extends Produit{
	private int poids;
	private Gaulois chasseur;
	
	public Sanglier(int poids,Gaulois chasseur) {
		this.nom = "sanglier";
		this.unite = Unite.KG;
		this.poids = poids;
		this.chasseur = chasseur;
	}
	
	@Override
	public String decrireProduit() {
		return nom + "de " + poids + unite.getValeur() + " chasse par " + chasseur + ".";
	}
}
