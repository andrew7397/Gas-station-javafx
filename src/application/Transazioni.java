package application;
/**
 * Classe che descrive le transazioni sia che esse siano in banconote, sia con carta
 * @author Andrea
 *
 */
public class Transazioni {
	private String modalita;
	private String nome;
	private String numeroCarta;
	private String exp;
	private double valore;
	/**
	 * 
	 * @param modalita carta o banconote
	 * @param nome Nome dell intestatario della carta di credito
	 * @param numeroCarta Numero della carta di credito
	 * @param exp // data di scadenza della carta di credito 
	 * @param valore //valore in euro della transazione
	 */
	public Transazioni(String modalita,String nome, String numeroCarta,String exp,double valore) {
		this.modalita = modalita;
		this.nome = nome;
		this.numeroCarta = numeroCarta;
		this.exp = exp;
		this.valore = valore;
	}

	public String getModalita() {
		return modalita;
	}

	public void setModalita(String modalita) {
		this.modalita = modalita;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getValore() {
		return valore;
	}

	public void setValore(double valore) {
		this.valore = valore;
	}

	public String getNumeroCarta() {
		return numeroCarta;
	}

	public void setNumeroCarta(String numeroCarta) {
		this.numeroCarta = numeroCarta;
	}

	public String getExp() {
		return exp;
	}

	public void setExp(String exp) {
		this.exp = exp;
	}
	
}
