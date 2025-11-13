package produit;

public class Poisson extends Produit {
	private String date;
	

	public Poisson(String date) {
		this.nom = "poisson";
		this.unite = Unite.Piece;
		this.date = date;
	}
	
	@Override
	public String decrireProduit() {
		return nom + " " + date + ".";
	}

}
