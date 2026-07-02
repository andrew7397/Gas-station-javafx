package application;

import java.io.IOException;
import Memento.*;
import Memento.Originator.Memento;

import java.util.Optional;
import java.util.concurrent.TimeUnit;


import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar.ButtonData;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogEvent;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Pair;
/**
 * Controller della scena principale
 * @author Andrea
 *
 */

public class SampleController {

	@FXML private RadioButton dieselButton;
	@FXML private RadioButton benzinaButton;
	@FXML private RadioButton gplButton;
	@FXML private Button button5;
	@FXML private Button button10;
	@FXML private Button button20;
	@FXML private Button button50;
	@FXML private Button buttonContanti;
	@FXML private Button ButtonCarta;
	@FXML private TextField stateLabel;
	@FXML private Button adminBtn;
	@FXML private TextField labelLitri;
	@FXML private TextField labelEuro;
	@FXML private Label prezzoBenzina;
	@FXML private Label prezzoGpl;
	@FXML private Label prezzoDiesel;
	
	
	
	//********************Secondo Distributore************************
	
	 	@FXML private TextField stateLabel1;
	 	@FXML private TextField labelLitri1;
	    @FXML private TextField labelEuro1;
	    @FXML private RadioButton benzinaButton1;
	    @FXML private RadioButton dieselButton1;
	    @FXML private RadioButton gplButton1;
	    @FXML private Button button51;
	    @FXML private Button button101;
	    @FXML private Button button201;
	    @FXML private Button button501;
	    @FXML private Button buttonContanti1;
	    @FXML private Button ButtonCarta1;
	    
	//***************fine dichiarazioni secondo distributore****************

	
    private Distributore distributori[] = new Distributore[3]; 
    private rifornimentoObj rifornimentoOggetto = new rifornimentoObj();
    private rifornimentoObj rifornimentoOggetto1 = new rifornimentoObj();
    private Originator originator = new Originator(); //si creano i due originator per gli stati dei due distributori previsti
    private Originator originator1 = new Originator();
    private Memento stato1  = originator.createMemento(); //si associa al memento un unico stato che corrisponde all'origine che coincide per i due distributori
    private Admin admin = Admin.getIstance();// Singleton Admin in modo da ritornare la stessa istanza 
    
    @FXML
    public void initialize() {
    	//nel caricamento della scena si inizializzano i distributori e le varie componenti della scena
    	distributori[0] = new Distributore(0);
    	distributori[1] = new Distributore(1);
    	stateLabel.setStyle("-fx-background-color: #24CC44; ");
    	labelLitri.setStyle("-fx-background-color: #24CC44; ");
    	labelEuro.setStyle("-fx-background-color: #24CC44; ");
    	
    	stateLabel1.setStyle("-fx-background-color: #24CC44; ");
    	labelLitri1.setStyle("-fx-background-color: #24CC44; ");
    	labelEuro1.setStyle("-fx-background-color: #24CC44; ");
    	prezzoBenzina.setText(Float.toString (admin.getPrezzoBenzina())); //carico i prezzi per il tabellone
    	prezzoDiesel.setText(Float.toString( admin.getPrezzoDiesel()));
    	prezzoGpl.setText(Float.toString(admin.getPrezzoGpl()));
    	originator.setOriginatorState(rifornimentoOggetto); //si setta lo stato originale del distributore0 il pattern memento che ci servira per annullare le operazioni in corso
    	originator1.setOriginatorState(rifornimentoOggetto1);//stecca cosa per il distributore1
    }
    
    // Seguiranno una serie di handler per gestire l interazione dell utente con la scena
    // gli handler sono definiti per entrambi i distributori, gli handler che terminano con 1 si riferiscono al secondo distributore
    //ogni volta che si gestisce un handler si procede ad aggiornale lo stato del originator in modo da poter fare un restore in caso di annullamento
   
    @FXML
    void sceltaBenzina(MouseEvent event) {
    	rifornimentoOggetto.setSceltaCarburante("benzina");
    	originator.setOriginatorState(rifornimentoOggetto);
    	stateLabel.setText("Scegli quantita");
    	labelLitri.setText("0.00");
    	dieselButton.setSelected(false);
    	gplButton.setSelected(false);
    }
    
    
    //***************scelta benzina secondo distrivutore************
    @FXML
    void sceltaBenzina1(MouseEvent event) {
    	rifornimentoOggetto1.setSceltaCarburante("benzina");
    	originator1.setOriginatorState(rifornimentoOggetto1);
    	stateLabel1.setText("Scegli quantita");
    	labelLitri1.setText("0.00");
    	dieselButton1.setSelected(false);
    	gplButton1.setSelected(false);
    }
    //*************************************************************
    @FXML
    void sceltaDiesel(MouseEvent event) {
    	rifornimentoOggetto.setSceltaCarburante("diesel");
    	originator.setOriginatorState(rifornimentoOggetto);
    	stateLabel.setText("Scegli quantita");
    	labelLitri.setText("0.00");
    	gplButton.setSelected(false);
    	benzinaButton.setSelected(false);
    }
    //*************scelta diesel secondo distributore**************
    @FXML
    void sceltaDiesel1(MouseEvent event) {
    	rifornimentoOggetto1.setSceltaCarburante("diesel");
    	originator1.setOriginatorState(rifornimentoOggetto1);
    	stateLabel1.setText("Scegli quantita");
    	labelLitri1.setText("0.00");
    	gplButton1.setSelected(false);
    	benzinaButton1.setSelected(false);
    }
    //*************************************************************
    
    @FXML
    void SceltaGpl(MouseEvent event) {
    	rifornimentoOggetto.setSceltaCarburante("gpl");
    	originator.setOriginatorState(rifornimentoOggetto);
    	stateLabel.setText("Scegli quantita");
    	labelLitri.setText("0.00");
    	dieselButton.setSelected(false);
    	benzinaButton.setSelected(false);
    }
    //**************scelta gpl secondo distributore*****************
    @FXML
    void SceltaGpl1(MouseEvent event) {
    	rifornimentoOggetto1.setSceltaCarburante("gpl");
    	originator1.setOriginatorState(rifornimentoOggetto1);
    	stateLabel1.setText("Scegli quantita");
    	labelLitri1.setText("0.00");
    	dieselButton1.setSelected(false);
    	benzinaButton1.setSelected(false);
    }
    //**************************************************************
    @FXML
    void quantitaScelta10(MouseEvent event) {
    	if( rifornimentoOggetto.getSceltaCarburante().length() != 0 )
    	{
    		labelEuro.setText(Float.toString(Float.valueOf(labelEuro.getText())+10));
  
    	}
    	
    }
    
    //**************secondo distrivutore ****************************
    @FXML
    void quantitaScelta101(MouseEvent event) {
    	if( rifornimentoOggetto1.getSceltaCarburante().length() != 0 )
    	{
    		labelEuro1.setText(Float.toString(Float.valueOf(labelEuro1.getText())+10));
  
    	}
    	
    }
    //******************************************************************
    @FXML
    void quantitaScelta20(MouseEvent event) {
    	if( rifornimentoOggetto.getSceltaCarburante().length() != 0 )
    	{
    		labelEuro.setText(Float.toString(Float.valueOf(labelEuro.getText())+20));
    	}
    }
    //******************secondo distributore****************************
    @FXML
    void quantitaScelta201(MouseEvent event) {
    	if( rifornimentoOggetto1.getSceltaCarburante().length() != 0 )
    	{
    		labelEuro1.setText(Float.toString(Float.valueOf(labelEuro1.getText())+20));
    	}
    }
    //*****************************************************************
    @FXML
    void quantitaScelta5(MouseEvent event) {
    	if( rifornimentoOggetto.getSceltaCarburante().length() != 0 )
    	{
    		labelEuro.setText(Float.toString(Float.valueOf(labelEuro.getText())+5));
    	}
    }
    //**************secondo distributore**********************
    @FXML
    void quantitaScelta51(MouseEvent event) {
    	if( rifornimentoOggetto1.getSceltaCarburante().length() != 0 )
    	{
    		labelEuro1.setText(Float.toString(Float.valueOf(labelEuro1.getText())+5));
    	}
    }
    //*****************************************************
    @FXML
    void quantitaScelta50(MouseEvent event) {
    	if( rifornimentoOggetto.getSceltaCarburante().length() != 0 )
    	{
    		labelEuro.setText(Float.toString(Float.valueOf(labelEuro.getText())+50));
    	}
    }
    //*******************secondo distributore**********
    @FXML
    void quantitaScelta501(MouseEvent event) {
    	if( rifornimentoOggetto1.getSceltaCarburante().length() != 0 )
    	{
    		labelEuro1.setText(Float.toString(Float.valueOf(labelEuro1.getText())+50));
    	}
    }
    //******************************************
   
    @FXML
    void sceltaCarta(MouseEvent event) throws InterruptedException {
    	if( Float.valueOf(labelEuro.getText()) != 0 )
    	{
    		stateLabel.setText("Pagamento effettuato!");
    		rifornimentoOggetto.setQuantita( Float.valueOf(labelEuro.getText()) );
    		rifornimentoOggetto.setPagamento("CartaDiCredito");
    		originator.setOriginatorState(rifornimentoOggetto);
    	}

    }
    //*********secondo distributore************
    @FXML
    void sceltaCarta1(MouseEvent event) throws InterruptedException {
    	if ( Float.valueOf(labelEuro1.getText()) != 0 )
    	{
    		stateLabel1.setText("Pagamento effettuato!");
    		rifornimentoOggetto1.setQuantita( Float.valueOf(labelEuro1.getText()) );
    		rifornimentoOggetto1.setPagamento("CartaDiCredito");
    		originator1.setOriginatorState(rifornimentoOggetto1);
    	}

    }
    //**************************************************
    @FXML
    void sceltaContanti(MouseEvent event) throws InterruptedException {
    	if( Float.valueOf(labelEuro.getText()) != 0 )
    	{
    		rifornimentoOggetto.setPagamento("Banconote");
    		rifornimentoOggetto.setQuantita( Float.valueOf(labelEuro.getText()) );
    		stateLabel.setText("Pagamento effettuato!");
    		originator.setOriginatorState(rifornimentoOggetto);
    	}
    }
    //******************secondo distributore*****************
    @FXML
    void sceltaContanti1(MouseEvent event) throws InterruptedException {
    	if( Float.valueOf(labelEuro1.getText()) != 0 )
    	{
    		rifornimentoOggetto1.setPagamento("Banconote");
    		rifornimentoOggetto1.setQuantita( Float.valueOf(labelEuro1.getText()) );
    		stateLabel1.setText("Pagamento effettuato!");
    		originator1.setOriginatorState(rifornimentoOggetto1);
    	}
    }
    //****************************************************
    @FXML
    void Annulla(MouseEvent event) {
    	originator.restoreMemento(stato1); //restora lo stato originale dell originator
    	dieselButton.setSelected(false);
    	benzinaButton.setSelected(false);
    	gplButton.setSelected(false);
    	labelEuro.setText("0.00");
    	stateLabel.setText("Rimborso Effettuato!");
    	
    }
    //***************secondo distributore*******************
    @FXML
    void Annulla1(MouseEvent event) {
    	originator1.restoreMemento(stato1);
    	dieselButton1.setSelected(false);
    	benzinaButton1.setSelected(false);
    	gplButton1.setSelected(false);
    	labelEuro1.setText("0.00");
    	stateLabel1.setText("Rimborso Effettuato!");
    	
    }
    //***************************************
    @FXML
    // uno degli handler principali della scena:
    //si controlla che il pulsante non sia premuto prima di aver inserito correttamente il carburante scelto e la quantita desiderata
    void Eroga(MouseEvent event) throws InterruptedException {
    	if(originator.getOriginatorState().getPagamento().length() !=0  ) { //se è stato scelto un pagamento
    		stateLabel.setText("Pagamento effettuato!");
    		  
    		//si chiama il metodo rifornisciCarburante con l oggetto rifornimento
    		labelLitri.setText(Float.toString( distributori[0].rifornisciCarburante(rifornimentoOggetto)));
    		
    		dieselButton.setSelected(false);
        	benzinaButton.setSelected(false);
        	gplButton.setSelected(false);
        	labelEuro.setText("0.00");
        	stateLabel.setText("Erogazione terminata!");
        	originator.restoreMemento(stato1); // alla fine dell erogazione si procede a ripristinare lo stato del distributore
    	}
    }
    
    
    //****************secondo*******************
    @FXML
    void Eroga1(MouseEvent event) throws InterruptedException {
    	if(originator1.getOriginatorState().getPagamento().length() !=0  ) {
    		stateLabel1.setText("Pagamento effettuato!");
    		labelLitri1.setText(Float.toString( distributori[1].rifornisciCarburante(rifornimentoOggetto1)));
    		dieselButton1.setSelected(false);
        	benzinaButton1.setSelected(false);
        	gplButton1.setSelected(false);
        	labelEuro1.setText("0.00");
        	
     
        	stateLabel1.setText("Erogazione terminata!");
        	originator1.restoreMemento(stato1); 
    	}
    }
  
    //l handel del pulsante per accedere alla parte amministrativa, crea una finestra di dialogo
    //dove verra chiesto l'username e la password per accedere ai dati sensibili del sistema
    @FXML
    void adminClicked(MouseEvent event) throws IOException { 
    	Dialog<Pair<String, String>> dialog = new Dialog<>();
    	dialog.setTitle("Login");
    	dialog.setHeaderText("Accedi per entrare nella sezione amministrativa!");
    	ButtonType loginButtonType = new ButtonType("Login", ButtonData.OK_DONE);
    	dialog.getDialogPane().getButtonTypes().addAll(loginButtonType, ButtonType.CANCEL);
    	GridPane grid = new GridPane();
    	grid.setHgap(10);
    	grid.setVgap(10);
    	grid.setPadding(new Insets(20, 150, 10, 10));
    	//si creano i campi necessari all inserimento
    	TextField username = new TextField();
    	username.setPromptText("Username");
    	PasswordField password = new PasswordField();
    	password.setPromptText("Password");
    	grid.add(new Label("Username:"), 0, 0);
    	grid.add(username, 1, 0);
    	grid.add(new Label("Password:"), 0, 1);
    	grid.add(password, 1, 1);
    	
    	
    	dialog.getDialogPane().setContent(grid);
    	//converte il risultato in pair string string appena il pulsante login è cliccato
    	dialog.setResultConverter(dialogButton -> {
    	    if (dialogButton == loginButtonType) {
    	        return new Pair<>(username.getText(), password.getText());
    	    }
    	    return null;
    	});
    	Optional<Pair<String, String>> result = dialog.showAndWait();
    	result.ifPresent(usernamePassword -> {
    	    if( usernamePassword.getKey().equals("admin") && usernamePassword.getValue().equals("admin") ) //se i dati inseriti sono giusti
    	    {
    	    	try {
					loadAdmin(); //mostra la schermata amministratore
					} catch (IOException e) {
						e.printStackTrace();
					}
    	    }
    	    else {
    	    	try {
					adminClicked(event); //ricarica evento
				} catch (IOException e) {
					e.printStackTrace();
				}
    	    }
    	    
    	});
    }
    	
    	
   //permette il caricamento della scena dell'admin
   private void loadAdmin() throws IOException 
   {
    	FXMLLoader loader = new FXMLLoader();
		loader.setLocation(Main.class.getResource("AdminScene.fxml"));
		Pane showAdmin = loader.load();
		
		Stage addDialogueStage = new Stage();
		addDialogueStage.setTitle("ADMIN");
		addDialogueStage.initModality(Modality.WINDOW_MODAL);
		
		Scene scene = new Scene(showAdmin);
		addDialogueStage.setScene(scene);
		addDialogueStage.showAndWait();
		addDialogueStage.onCloseRequestProperty();
		initialize();
   }

}
