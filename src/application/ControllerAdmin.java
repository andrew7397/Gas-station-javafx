package application;

import com.mongodb.BasicDBObject;
import com.mongodb.DB;
import com.mongodb.DBCollection;
import com.mongodb.DBCursor;
import com.mongodb.DBObject;
import com.mongodb.MongoClient;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
//Controller della scena Admin
public class ControllerAdmin {

    @FXML private TextField prezzoBenzinaField;
    @FXML private Button aggiornaBenzina;
    @FXML private TextField prezzoDieselField;
    @FXML private Button aggiornaDiesel;
    @FXML private TextField prezzoGplField;
    @FXML private Button aggiornaGpl;
    @FXML private Label labelGiacenzaBenzina;
    @FXML private Label labelGiacenzaDiesel;
    @FXML private Label labelGiacenzaGpl;
    @FXML private javafx.scene.control.MenuBar MenuBar;
	@FXML private ProgressBar BarBenzina;
    @FXML private ProgressBar BarDiesel;
    @FXML private ProgressBar BarGpl;
    @FXML private Label percentualeBenzina;
    @FXML private Label percentualeDiesel;
    @FXML private Label percentualeGpl;
    @FXML private Label disponibiliTotatiBenzina;
    @FXML private Label disponibiliTotaliDiesel;
    @FXML private Label disponibiliTotaliGpl;
    @FXML private MenuItem close;
    @FXML private MenuItem prezziCarburante;
    @FXML private MenuItem modificaGiacenze;
    @FXML private Pane panePrezziBenzina;
    @FXML private Pane PaneModificaGiacenze;
    @FXML private TextField labelAggiungiBenzina;
    @FXML private TextField labelAggiungiDiesel;
    @FXML private TextField labelAggiungiGpl;
    @FXML private Pane PaneConsumi;
    @FXML private MenuItem ConsumiDistributore1;
    @FXML private MenuItem ConsumiDistributore2;
    @FXML private PieChart ChartDIstributore1;
    @FXML private PieChart ChartDIstributore2;
    @FXML private Pane paneGuadagni;
    @FXML private TableView<Transazioni> tableview;

    private Admin admin = Admin.getIstance();
	private Serbatoio serbatoio = Serbatoio.getInstance();
    @FXML
    public void initialize() {
    	
    	prezzoBenzinaField.setText(Float.toString( admin.getPrezzoBenzina() )    );
    	prezzoDieselField.setText(Float.toString( admin.getPrezzoDiesel())  )   ;
    	prezzoGplField.setText(Float.toString(admin.getPrezzoGpl()));
    	BarBenzina.setProgress(serbatoio.getLitriBenzina() / serbatoio.getMaxLitriBenzina()  );
    	BarDiesel.setProgress(serbatoio.getLitriDiesel() / serbatoio.getMaxLitriDiesel() );
    	BarGpl.setProgress(serbatoio.getLitriGpl() / serbatoio.getMaxLitriGpl());
    	percentualeBenzina.setText(Float.toString(Math.round(serbatoio.getLitriBenzina() / serbatoio.getMaxLitriBenzina()*100))+"%");
    	percentualeDiesel.setText(Float.toString(Math.round(serbatoio.getLitriDiesel() / serbatoio.getMaxLitriDiesel()*100))+"%");
    	percentualeGpl.setText(Float.toString(Math.round(serbatoio.getLitriGpl() / serbatoio.getMaxLitriGpl()*100))+"%");
    	disponibiliTotatiBenzina.setText(Float.toString(Math.round(serbatoio.getLitriBenzina()))+"/1000 L");
    	disponibiliTotaliDiesel.setText(Float.toString(Math.round(serbatoio.getLitriDiesel()))+"/1000 L");
    	disponibiliTotaliGpl.setText(Float.toString(Math.round(serbatoio.getLitriGpl()))+"/1000 L");
    	//********** piccolo hack************(per avere il menu cliccabile)***
    	Label label = new Label("Incassi");
        label.setOnMouseClicked(mouseEvent->{Guadagni();});
        Menu menu = new Menu("", label);
        MenuBar.getMenus().add(menu);
        //********************************************************************
    } 
    @FXML
    void aggiornaBenzina(MouseEvent event) {
       	admin.setPrezzoBenzina(Float.valueOf( prezzoBenzinaField.getText() )) ;        
    }

    @FXML
    void aggiornaDiesel(MouseEvent event) {
    	admin.setPrezzoDiesel(Float.valueOf( prezzoDieselField.getText() )) ; 
    }

    @FXML
    void aggiornaGpl(MouseEvent event) {
    	admin.setPrezzoGpl(Float.valueOf( prezzoGplField.getText() )) ;
    }
    
    @FXML
    void close(ActionEvent event) {
    	Stage stage = (Stage) MenuBar.getScene().getWindow();
    	stage.close();
    	
    	
    }
    @FXML
    void prezziCarburante(ActionEvent event) {
    	panePrezziBenzina.setVisible(true);
    	PaneModificaGiacenze.setVisible(false);
    	PaneConsumi.setVisible(false);
    	paneGuadagni.setVisible(false);
    }
    @FXML
    void modificaGiacenze(ActionEvent event) {
    	panePrezziBenzina.setVisible(false);
    	PaneModificaGiacenze.setVisible(true);
    	PaneConsumi.setVisible(false);
    	paneGuadagni.setVisible(false);
    }

    @FXML
    void updateBenzina(MouseEvent event) {
    	serbatoio.aggiungiLitriBenzina( Float.valueOf (labelAggiungiBenzina.getText()));
    	initialize();
    }

    @FXML
    void updateDiesel(MouseEvent event) {
    	serbatoio.aggiungiLitriDiesel( Float.valueOf (labelAggiungiDiesel.getText()));
    	initialize();
    }

    @FXML
    void updateGpl(MouseEvent event) {
    	serbatoio.aggiungiLitriGpl( Float.valueOf (labelAggiungiGpl.getText()));
    	initialize();
    }
    

    @FXML
    void ConsumiDistributore1(ActionEvent event) {
    	panePrezziBenzina.setVisible(false);
    	PaneModificaGiacenze.setVisible(false);
    	paneGuadagni.setVisible(false);
    	PaneConsumi.setVisible(true);
    	double consumoBenzina = 0.0;
    	double consumoDiesel = 0.0;
    	double consumoGpl = 0.0;
    	MongoClient mongoClient = new MongoClient("localhost", 27017);
    	DB database = mongoClient.getDB("admin");
    	DBCollection collezioneConsumi = database.getCollection("consumi");
    	DBObject queryBenzinaDistributore0 = new BasicDBObject("nome", "benzina")
    												   .append("idDistributore", 0);
    	DBObject queryDieselDistributore0 = new BasicDBObject("nome", "diesel")
				   									  .append("idDistributore", 0);
    	DBObject queryGplDistributore0 = new BasicDBObject("nome", "gpl")
    												.append("idDistributore", 0);
    	
    	
    	
    	DBCursor cursorBenzina = collezioneConsumi.find(queryBenzinaDistributore0);
    	while(cursorBenzina.hasNext()) {
    		consumoBenzina = consumoBenzina + (double)cursorBenzina.next().get("litri");
    	}
    	
    	
    	DBCursor cursorDiesel = collezioneConsumi.find(queryDieselDistributore0);
    	while(cursorDiesel.hasNext()) {
    		consumoDiesel = consumoDiesel + (double)cursorDiesel.next().get("litri");
    	}
    	
    	DBCursor cursorGpl = collezioneConsumi.find(queryGplDistributore0);
    	while(cursorGpl.hasNext()) {
    		consumoGpl = consumoGpl + (double)cursorGpl.next().get("litri");
    	}
    	
    	ObservableList<PieChart.Data> pieChartData =
                FXCollections.observableArrayList(
                new PieChart.Data("Benzina", consumoBenzina),
                new PieChart.Data("Diesel", consumoDiesel),
                new PieChart.Data("Gpl", consumoGpl));
    	ChartDIstributore1.setData(pieChartData);
    	
    }
    @FXML
    void ConsumiDistributore2(ActionEvent event) {
    	panePrezziBenzina.setVisible(false);
    	PaneModificaGiacenze.setVisible(false);
    	paneGuadagni.setVisible(false);
    	PaneConsumi.setVisible(true);
    	System.out.println("condumi");
    	double consumoBenzina = 0.0;
    	double consumoDiesel = 0.0;
    	double consumoGpl = 0.0;
    	MongoClient mongoClient = new MongoClient("localhost", 27017);
    	DB database = mongoClient.getDB("admin");
    	DBCollection collezioneConsumi = database.getCollection("consumi");
    	DBObject queryBenzinaDistributore1 = new BasicDBObject("nome", "benzina")
    												   .append("idDistributore", 1);
    	DBObject queryDieselDistributore1 = new BasicDBObject("nome", "diesel")
				   									  .append("idDistributore", 1);
    	DBObject queryGplDistributore1 = new BasicDBObject("nome", "gpl")
    												.append("idDistributore", 1);
    	
    	
    	
    	DBCursor cursorBenzina = collezioneConsumi.find(queryBenzinaDistributore1);
    	while(cursorBenzina.hasNext()) {
    		consumoBenzina = consumoBenzina + (double)cursorBenzina.next().get("litri");
    	}
    	
    	
    	DBCursor cursorDiesel = collezioneConsumi.find(queryDieselDistributore1);
    	while(cursorDiesel.hasNext()) {
    		consumoDiesel = consumoDiesel + (double)cursorDiesel.next().get("litri");
    	}
    	
    	DBCursor cursorGpl = collezioneConsumi.find(queryGplDistributore1);
    	while(cursorGpl.hasNext()) {
    		consumoGpl = consumoGpl + (double)cursorGpl.next().get("litri");
    	}
    	
    	ObservableList<PieChart.Data> pieChartData =
                FXCollections.observableArrayList(
                new PieChart.Data("Benzina", consumoBenzina),
                new PieChart.Data("Diesel", consumoDiesel),
                new PieChart.Data("Gpl", consumoGpl));
    	ChartDIstributore2.setData(pieChartData);
    }
    @FXML
    void Guadagni() {
    	panePrezziBenzina.setVisible(false);
    	PaneModificaGiacenze.setVisible(false);
    	PaneConsumi.setVisible(false);
    	paneGuadagni.setVisible(true);
    	ObservableList<Transazioni> lista = FXCollections.observableArrayList();
       	MongoClient mongoClient = new MongoClient("localhost", 27017);
    	DB database = mongoClient.getDB("admin");
    	DBCollection collezioneGuadagno = database.getCollection("guadagno");
    	
    	TableColumn modalita = new TableColumn("Modalita");
        modalita.setCellValueFactory(new PropertyValueFactory<>("modalita"));
        TableColumn nome = new TableColumn("Nome");
        nome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        TableColumn numeroCarta = new TableColumn("Numero Carta");
        numeroCarta.setCellValueFactory(new PropertyValueFactory<>("numeroCarta"));
        TableColumn exp = new TableColumn("Exp");
        exp.setCellValueFactory(new PropertyValueFactory<>("exp"));
        
        
        
        TableColumn valoreEuro = new TableColumn("Valore");
        valoreEuro.setCellValueFactory(new PropertyValueFactory<>("valore"));
        
        tableview.getColumns().addAll(modalita,nome,numeroCarta,exp,valoreEuro);
        tableview.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        
        DBCursor cursore = collezioneGuadagno.find();
 
        while(cursore.hasNext())
        {
        	DBObject obj = cursore.next();
        	Transazioni transazione;
        	if(obj.get("pagamento").toString().equals("carta") )
        	{
        		transazione = new Transazioni( obj.get("pagamento").toString(),
        							  				   obj.get("nome").toString(),
        							  				   obj.get("numeroCarta").toString(),
        							  				   obj.get("exp").toString(),
        											   (double)obj.get("quantita"));
        	}
        	else {
        		transazione = new Transazioni( obj.get("pagamento").toString(),
        													"-","-","-",
        												  (double)obj.get("quantita"));
        	}
        	
        	
        	
        	
        	lista.add(transazione);
        	
        } 
        
        tableview.setItems(lista);
        
    }

}
