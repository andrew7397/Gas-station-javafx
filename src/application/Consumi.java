package application;

import com.mongodb.BasicDBObject;
import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.DBObject;
import com.mongodb.MongoClient;
/**
 * Inserisce i consumi nel database
 * @author Andrea
 *
 */
public class Consumi {

	private static MongoClient mongoClient = new MongoClient("localhost", 27017);
	private static DB database = mongoClient.getDB("admin");
	private static DBCollection collezioneConsumi = database.getCollection("consumi");
	/**
	 * Metodo statico per inserire i consumi nel db
	 * @param nome Nome del carburante da inserire (Benzina,Diesel o Gpl)
	 * @param litri Quantita in litri da aggiungere ai consumi
	 * @param idDistributore da quale distributore è stato effettuato il consumo
	 */
	public static void insert(String nome,float litri,int idDistributore) {
		DBObject inserisci = new BasicDBObject("nome", nome);
		inserisci.put("litri",litri);
		inserisci.put("idDistributore",idDistributore);
		collezioneConsumi.insert(inserisci);
		
	}
}
