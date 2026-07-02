package PatternStrategy;

import com.mongodb.BasicDBObject;
import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.DBObject;
import com.mongodb.MongoClient;
/**
 * Classe concreteStrategy per la gestione del pagamento in contanti
 * @author Andrea
 *
 */
public class Banconote implements PagamentoStrategy{
	private MongoClient mongoClient = new MongoClient("localhost", 27017);
	private DB database = mongoClient.getDB("admin");
	private DBCollection collezione = database.getCollection("guadagno");
	private DBObject inserisci = new BasicDBObject("pagamento", "banconote");
		public Banconote() {
			super();
		}
		@Override
		public boolean pagamento(float amount) {
			inserisci.put("quantita", amount);
			collezione.insert(inserisci); //inserisce il pagamento nel database per i guadagni
			return true; 
		}
}
