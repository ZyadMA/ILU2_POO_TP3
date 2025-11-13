package produit;

public enum Unite {
	KG("kg"),
	G("g"),
	L("l"),
	CL("cl"),
	ML("ml"),
	Piece("piece");
	
	private String valeur;
	
	Unite(String valeur) {
		this.valeur = valeur;
	}
	
	public String getValeur() {
		return valeur;
	}
}
