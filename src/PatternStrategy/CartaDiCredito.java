package PatternStrategy;
import java.util.Date;

import com.mongodb.BasicDBObject;
import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.DBObject;
import com.mongodb.MongoClient;
/**
 * Classe ConcreteStrategy per la gestione del pagamento con la carta di credito
 * @author Andrea
 *
 */
public class CartaDiCredito implements PagamentoStrategy {

	private final String nome;
	private final String numeroCarta;
	private final String scadenza;
	private MongoClient mongoClient = new MongoClient("localhost", 27017);
	private DB database = mongoClient.getDB("admin");
	private DBCollection collezione = database.getCollection("guadagno");
	
	
	public String getName() {
		return nome;
	}

	public String getCardNumber() {
		return numeroCarta;
	}

	public String getExpires() {
		return scadenza;
	}
	/**
	 * 
	 * @param nome Nome intestatario della carta
	 * @param numeroCarta Numero della carta
	 * @param scadenza Scadenza della carta
	 */
	public CartaDiCredito(String nome, String numeroCarta, String scadenza) {
		super();
		this.nome = nome;
		this.numeroCarta = numeroCarta;
		this.scadenza = scadenza;
	}

	@Override
	public boolean pagamento(float amount) {
		DBObject inserisci = new BasicDBObject("pagamento", "carta");
		inserisci.put("nome",this.nome);
		inserisci.put("numeroCarta",this.numeroCarta);
		inserisci.put("exp", this.scadenza);
		inserisci.put("quantita", amount);
		collezione.insert(inserisci); // alla fine inserisce il pagamento nel database dei guadagni
		return true; 
	}
}