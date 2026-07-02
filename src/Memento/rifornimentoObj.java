package Memento;
/**
 * Classe utilizzata per incapsulare un intera richiesta di rifornimento.
 * 
 * @author Andrea
 *
 */
public class rifornimentoObj {
	private String sceltaCarburante;
	private float quantita;
	private String pagamento;
	
	public rifornimentoObj() {
		quantita=0;
	}
	
	public String getSceltaCarburante() {
		return sceltaCarburante;
	}
	public void setSceltaCarburante(String sceltaCarburante) {
		this.sceltaCarburante = sceltaCarburante;
	}
	public float getQuantita() {
		return quantita;
	}
	public void setQuantita(float quantita) {
		this.quantita = quantita;
	}
	public String getPagamento() {
		return pagamento;
	}
	public void setPagamento(String pagamento) {
		this.pagamento = pagamento;
	}
}
