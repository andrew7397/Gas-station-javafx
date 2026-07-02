package application;

import org.bson.Document;

import com.mongodb.BasicDBObject;
import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.DBCursor;
import com.mongodb.DBObject;
import com.mongodb.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
/**
 * La classe Serbatoio è la classe che si occupa di gestire i litri venduti ai clienti
 * o acquistati dal proprietario.Classe con Singleton, in modo da rendere la risorsa condivisibile sia dai distributori
 * che dal proprietario
 * @author Andrea
 *
 */
public class Serbatoio { 
	private static Serbatoio istanza;
	private float maxLitriBenzina = 1000;
	private float maxLitriDiesel = 1000;
	private float maxLitriGpl = 1000;
	private float litriBenzina;
	private float litriDiesel;
	private float litriGpl;
	private MongoClient mongoClient = new MongoClient("localhost", 27017);
	private DB database = mongoClient.getDB("admin");
	private DBCollection collezione = database.getCollection("Serbatoio");
	private DBObject queryBenzina = new BasicDBObject("nome", "benzina"); //prima parte della query per trovare il valore della benzina nel db
	private DBObject queryDiesel = new BasicDBObject("nome", "diesel");//prima parte della query per trovare il valore del diesel nel db
	private DBObject queryGpl = new BasicDBObject("nome", "gpl");//prima parte della query per trovare il valore del gpl nel db
	
	private Serbatoio() {
		//query con il db per recuperare i valori dei litri per i 3 carburanti gestiti
		DBObject resultQueryBenzina = collezione.findOne(queryBenzina);
		litriBenzina = Float.valueOf( (resultQueryBenzina.get("litriDisponibili").toString()));
			
		DBObject resultQueryDiesel = collezione.findOne(queryDiesel);
		litriDiesel = Float.valueOf( (resultQueryDiesel.get("litriDisponibili").toString()));
			
		DBObject resultQueryGpl = collezione.findOne(queryGpl);
		litriGpl = Float.valueOf( (resultQueryGpl.get("litriDisponibili").toString()));
			

		 
	}
	/**
	 * Pattern Singleton 
	 * @return Serbatoio
	 */
	public static Serbatoio getInstance() { //implementazione singleton
		if( istanza == null ) {
			istanza = new Serbatoio ();
		}
		return istanza;
	}
	
	
	
	public float getLitriBenzina() {
		return litriBenzina;
	}
	/**
	 * @param litriBenzina Aggiungere litri al serbatoio
	 */
	public void aggiungiLitriBenzina(float litriBenzina) {
		this.litriBenzina = this.litriBenzina + litriBenzina; //aggiorno il valore locale bel carburante
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("litriDisponibili", this.litriBenzina)); 
		collezione.update(queryBenzina, updatedDocument); //si aggiorna anche il valore nel db
	}
	/**
	 * @param quantita Decrementare litri dal serbatoio
	 */
	public void decrementaBenzina(float quantita) {
		this.litriBenzina = this.litriBenzina - quantita/*litri*/;
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("litriDisponibili", this.litriBenzina));
		collezione.update(queryBenzina, updatedDocument);
		
		
	}
	public float getLitriDiesel() {
		return litriDiesel;
	}
	/**
	 * @param litriDiesel  Aggiunge litri al serbatoio
	 */
	public void aggiungiLitriDiesel(float litriDiesel) {
		this.litriDiesel = this.litriDiesel + litriDiesel;
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("litriDisponibili", this.litriDiesel));
		collezione.update(queryDiesel, updatedDocument);
	}
	/**
	 * @param quantita Decrementa litri dal serbatoio
	 */
	public void decrementaDiesel(float quantita) {
		this.litriDiesel = this.litriDiesel - quantita;
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("litriDisponibili", this.litriDiesel));
		collezione.update(queryDiesel, updatedDocument);
		
	}
	public float getLitriGpl() {
		return litriGpl;
	}
	/**
	 * @param litriGpl Aggiungi litri al serbatoio
	 */
	public void aggiungiLitriGpl(float litriGpl) {
		this.litriGpl = this.litriGpl + litriGpl;
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("litriDisponibili", this.litriGpl));
		collezione.update(queryGpl, updatedDocument);
	}
	/**
	 * @param quantita decrementa litri dal serbatoio
	 */
	public void decrementaGpl(float quantita) {
		this.litriGpl = this.litriGpl - quantita;
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("litriDisponibili", this.litriGpl));
		collezione.update(queryGpl, updatedDocument);
	}
	public float getMaxLitriBenzina() {
		return maxLitriBenzina;
	}
	
	public float getMaxLitriDiesel() {
		return maxLitriDiesel;
	}
	
	public float getMaxLitriGpl() {
		return maxLitriGpl;
	}
	
	
	
}
