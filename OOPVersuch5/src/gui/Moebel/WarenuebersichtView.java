package gui.Moebel;



import business.Moebelstueck.Moebelstueck;
import business.Moebelstueck.MoebelstueckModel;
import business.MoebelstueckGardiene.Gardine;
import business.MoebelstueckGardiene.GardineModel;
import javafx.event.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.Pane;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import ownUtil.*;

public class WarenuebersichtView {
	
	private WarenuebersichtControl warenuebersichtControl;
	private MoebelstueckModel moebelstueckModel;
	private GardineModel gardineModel; 
    	//---Anfang Attribute der grafischen Oberflaeche---
    	private Pane pane = new  Pane();
    	private Label lblAnzeigeMoebel     = new Label("Anzeige M�belst�cke");
    	private TextArea txtAnzeigeMoebel  = new TextArea();
    	private Button btnAnzeigeMoebel = new Button("Anzeige");
    	
    	private Label lblAnzeigegardine    = new Label("Anzeige gardine");
    	private TextArea txtAnzeigegardine  = new TextArea();
    	private Button btnAnzeigegardine = new Button("csv-Import und Anzeige");
    	//-------Ende Attribute der grafischen Oberflaeche-------
    
    	
    	public WarenuebersichtView(MoebelstueckModel moebelstueckModel, WarenuebersichtControl warenuebersichtControl,Stage primaryStage, GardineModel gardineModel){
    		Scene scene = new Scene(this.pane, 560, 340);
    		primaryStage.setScene(scene);
    		primaryStage.setTitle("Anzeige der Warenuebersicht");
    		primaryStage.show();
    		this.warenuebersichtControl = warenuebersichtControl;
    		this.moebelstueckModel = moebelstueckModel;
    		this.gardineModel=gardineModel; 
    		this.initListener();
    		this.initKomponenten(); 
    		this.initKomponentenGardine();
    		this.initListenerGardine();
    	}
    	
    	private void initKomponenten(){
    		// Label
 		Font font = new Font("Arial", 20);
       	lblAnzeigeMoebel.setLayoutX(310);
    		lblAnzeigeMoebel.setLayoutY(40);
    		lblAnzeigeMoebel.setFont(font);
    		lblAnzeigeMoebel.setStyle("-fx-font-weight: bold;"); 
    		pane.getChildren().add(lblAnzeigeMoebel);           
    		// Textbereich	
    		txtAnzeigeMoebel.setEditable(false);
    		txtAnzeigeMoebel.setLayoutX(310);
    		txtAnzeigeMoebel.setLayoutY(90);
    		txtAnzeigeMoebel.setPrefWidth(220);
    		txtAnzeigeMoebel.setPrefHeight(185);
    		pane.getChildren().add(txtAnzeigeMoebel);        	
    		        	// Button
    		          	btnAnzeigeMoebel.setLayoutX(310);
    		        	btnAnzeigeMoebel.setLayoutY(290);
    		        	pane.getChildren().add(btnAnzeigeMoebel); 
    	}

    	private void initKomponentenGardine(){
    		// Label
 		Font font = new Font("Arial", 20);
       		lblAnzeigegardine.setLayoutX(20);
    		lblAnzeigegardine.setLayoutY(40);
    		lblAnzeigegardine.setFont(font);
    		lblAnzeigegardine.setStyle("-fx-font-weight: bold;"); 
    		pane.getChildren().add(lblAnzeigegardine);           
    		// Textbereich	
    		txtAnzeigegardine.setEditable(false);
    		txtAnzeigegardine.setLayoutX(20);
    		txtAnzeigegardine.setLayoutY(90);
    		txtAnzeigegardine.setPrefWidth(220);
    		txtAnzeigeMoebel.setPrefHeight(185);
    		pane.getChildren().add(txtAnzeigegardine);        	
    		        	// Button
    		          	btnAnzeigegardine.setLayoutX(20);
    		        	btnAnzeigegardine.setLayoutY(290);
    		        	pane.getChildren().add(btnAnzeigegardine); 
    	}
    	   
    	   private void initListenerGardine() {
    		    btnAnzeigegardine.setOnAction(
    	 			new EventHandler<ActionEvent>() {
    		    		@Override
    		        	public void handle(ActionEvent e) {
    		    			zeigeGardineAn();
    		        	} 
    	   	    });
    	    }
    	   
    	   private void initListener() {
   		    btnAnzeigeMoebel.setOnAction(
   	 			new EventHandler<ActionEvent>() {
   		    		@Override
   		        	public void handle(ActionEvent e) {
   		    			zeigeMoebelstueckAn();
   		        	} 
   	   	    });
   	    }
    	   public void zeigeMoebelstueckAn(){
		    	if(this.moebelstueckModel.getMoebelstueck().size() > 0){
		    		 StringBuffer text = new StringBuffer(); 
		    		 for(Moebelstueck moebelstueck: this.moebelstueckModel.getMoebelstueck()) {
		    			 text.append(moebelstueck.gibMoebelstueckZurueck(' '));
		    			 text.append("\n \n"); 
		    		 }
		    		 this.txtAnzeigeMoebel.setText(text.toString());
		    	} 
		    	else{
		    		zeigeInformationsfensterAn("Bisher wurde keine Moebelstueck aufgenommen!");
		    	}
		    }    
    	   private void zeigeGardineAn() {

    		   warenuebersichtControl.leseGardineAusCsvDatei();
    		        

    		    if (gardineModel.getGardine().size() > 0) {

    		        StringBuffer text = new StringBuffer();

    		        for (Gardine g
    		                : gardineModel.getGardine()) {

    		            text.append(
    		                g.gibGardineZurueck(' ')
    		                + "\n"
    		            );
    		        }

    		        this.txtAnzeigegardine
    		            .setText(text.toString());
    		    }
    		    else {

    		        zeigeInformationsfensterAn(
    		            "Es gibt keine Gardiene in der csv-Datei!"
    		        );
    		    }
    		}
    	   
    	   void zeigeFehlermeldungsfensterAn(String meldung) {

    		    new MeldungsfensterAnzeiger(
    		        AlertType.ERROR,
    		        "Fehler",
    		        meldung
    		    ).zeigeMeldungsfensterAn();
    		}
    	   
		    public void zeigeInformationsfensterAn(String meldung){
		    	new MeldungsfensterAnzeiger(AlertType.INFORMATION,
		    		"Information", meldung).zeigeMeldungsfensterAn();
		    }	
    	    

}
