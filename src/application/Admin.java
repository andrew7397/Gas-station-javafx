package application;
import PatternStrategy.*;

import java.util.Random;

import com.github.javafaker.Faker;
import com.mongodb.BasicDBObject;
import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.DBObject;
import com.mongodb.MongoClient;
/**
 * La classe Admin è la classe che si occupa di gestire le richieste di vendita
 * dai vari distributori, di gestire il prezzo dei carburanti, di gestire i 
 * guadagni e le vendite
 * Nella classe Admin è implementato il Singleton per evitare istanze superflue
 * @author Andrea
 *
 */
public class Admin { //singleton
		
	private static Admin istance;
	private float prezzoBenzina;
	private float prezzoDiesel;
	private float prezzoGpl;
	private Serbatoio serbatoio = Serbatoio.getInstance();
	
	//*****Connessione al database MongoDb************
	private MongoClient mongoClient = new MongoClient("localhost", 27017);
	private DB database = mongoClient.getDB("admin");
	private DBCollection collezionePrezzi = database.getCollection("prezzi");
	//************************************************
	
	private DBObject queryBenzina = new BasicDBObject("nome", "benzina");//query preliminari per la ricerca nel db dei vari carburanti
	private DBObject queryDiesel = new BasicDBObject("nome", "diesel");
	private DBObject queryGpl = new BasicDBObject("nome", "gpl");


	private Admin() {
		DBObject resultQueryBenzina = collezionePrezzi.findOne(queryBenzina);
		prezzoBenzina = Float.valueOf( (resultQueryBenzina.get("prezzo").toString()));
		
		DBObject resultQueryDiesel = collezionePrezzi.findOne(queryDiesel);
		prezzoDiesel = Float.valueOf( (resultQueryDiesel.get("prezzo").toString()));
			
		DBObject resultQueryGpl = collezionePrezzi.findOne(queryGpl);
		prezzoGpl = Float.valueOf( (resultQueryGpl.get("prezzo").toString()));
		
	}
	/**
	 * Singleton su Admin per condividere la risorsa
	 * @return Admin
	 */
	public static Admin getIstance() {
		if( istance == null ) {
			istance = new Admin ();
		}
		return istance;
	}
	
	// metodo che richiama lo stragery implementato per gestire le diverse modalita di pagamento
	private boolean pay(PagamentoStrategy paymentMethod,float amount){
		return paymentMethod.pagamento(amount);
	}
	
	public float getPrezzoBenzina() {
		return prezzoBenzina;
	}
	public void setPrezzoBenzina ( float prezzo) {// ad ogni set o get di un prezzoCarburante viene effettuato anche l aggiornamento del db
		prezzoBenzina = prezzo;
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("prezzo", this.prezzoBenzina));
		collezionePrezzi.update(queryBenzina, updatedDocument);
	}
	
	
	public float getPrezzoDiesel() {
		return prezzoDiesel;
	}
	public void setPrezzoDiesel ( float prezzo) {
		prezzoDiesel = prezzo;
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("prezzo", this.prezzoDiesel));
		collezionePrezzi.update(queryDiesel, updatedDocument);
	}
	
	public float getPrezzoGpl() {
		return prezzoGpl;
	}
	public void setPrezzoGpl ( float prezzo) {
		prezzoGpl = prezzo;
		BasicDBObject updatedDocument = new BasicDBObject();
		updatedDocument.append("$set", new BasicDBObject().append("prezzo", this.prezzoGpl));
		collezionePrezzi.update(queryGpl, updatedDocument);
		
	}
	
	public float giacenzaBenzina() {
		return serbatoio.getLitriBenzina();
	}
	
	public float giacenzaDiesel() {
		return serbatoio.getLitriDiesel();
	}
	public float giacentaGpl() {
		return serbatoio.getLitriGpl();
	}
	
	
	
	/**
	 * Metodo invocato dal distributore al momento della vendita di un quantitativo 
	 * di carburante
	 * @param quantita indica in euro quanto carburante si vuole vendere
	 * @param idDistributore indica l id del distributore da cui è arrivata la richiesta di vendita
	 * @param pagamento //modalita di pagamento (carta/banconote) scelta
	 */
	
	
	public void acquistoBenzina(float quantita/*euro*/,int idDistributore,String pagamento) {
		serbatoio.decrementaBenzina(quantita/prezzoBenzina);
		Consumi.insert("benzina", quantita/prezzoBenzina, idDistributore);
		//metodo insert di una classe statica che si occupa semplicemente di aggiornare i consumi del db
		switch(pagamento)
		{
			case("CartaDiCredito"):
				Faker faker = new Faker(); //chicca di github per generare nomi randomicamente
				pay( new CartaDiCredito(faker.name().fullName() ,"5333171056326559","07/20") ,quantita); // per effettuare il pagamento si specifica la modalita di pagamento desiderata
				break;
			case("Banconote"):
				pay (new Banconote(), quantita);
				break;
		}
	}
	/**
	 * Metodo invocato dal distributore al momento della vendita di un quantitativo 
	 * di carburante
	 * @param quantita indica in euro quanto carburante si vuole vendere
	 * @param idDistributore indica l id del distributore da cui è arrivata la richiesta di vendita
	 * @param pagamento //modalita di pagamento (carta/banconote) scelta
	 */
	
	public void acquistoDiesel(float quantita,int idDistributore,String pagamento) {
		serbatoio.decrementaDiesel(quantita/prezzoDiesel);
		Consumi.insert("diesel", quantita/prezzoDiesel, idDistributore);
		switch(pagamento)
		{
			case("CartaDiCredito"):
				Faker faker = new Faker();
				pay( new CartaDiCredito(faker.name().fullName() ,"5333171056326559","07/20") ,quantita);
				break;
			case("Banconote"):
				pay (new Banconote(), quantita);
				break;
		}
	}
	/**
	 * Metodo invocato dal distributore al momento della vendita di un quantitativo 
	 * di carburante
	 * @param quantita indica in euro quanto carburante si vuole vendere
	 * @param idDistributore indica l id del distributore da cui è arrivata la richiesta di vendita
	 * @param pagamento //modalita di pagamento (carta/banconote) scelta
	 */
	
	public void acquistoGpl(float quantita/*euro*/,int idDistributore,String pagamento) {
		serbatoio.decrementaGpl(quantita/prezzoGpl);
		Consumi.insert("gpl", quantita/prezzoGpl, idDistributore);
		switch(pagamento)
		{
			case("CartaDiCredito"):
				Faker faker = new Faker();
				pay( new CartaDiCredito(faker.name().fullName() ,"5333171056326559","07/20") ,quantita);
				break;
			case("Banconote"):
				pay (new Banconote(), quantita);
				break;
		}
	}
	
}