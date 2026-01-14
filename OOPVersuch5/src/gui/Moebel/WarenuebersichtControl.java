package gui.Moebel;

import java.io.IOException;


import business.Moebelstueck.MoebelstueckModel;
import business.MoebelstueckGardiene.GardineModel;
import javafx.stage.Stage;
import ownUtil.Observer;

	public class WarenuebersichtControl implements Observer {
		private WarenuebersichtView warenuebersichtView;
		private MoebelstueckModel moebelstueckModel;
		private GardineModel gardineModel; 
		
		public WarenuebersichtControl(Stage primaryStage){
			this.moebelstueckModel = MoebelstueckModel.getInstance();
			this.gardineModel= GardineModel.getInstance();
			this.warenuebersichtView = new WarenuebersichtView(moebelstueckModel, this, primaryStage, gardineModel);
			moebelstueckModel.addObserver(this);
		}



		public void update() {
			warenuebersichtView.zeigeMoebelstueckAn(); 
			
		}
		

	 	public void leseGardineAusCsvDatei(){
			try{
				this.gardineModel.leseGardineAusCsvDatei();
			}
			catch(IOException exc){
				this.warenuebersichtView.zeigeFehlermeldungsfensterAn("Unbekannter Fehler beim Lesen von ");
			}
			catch(Exception exc){
				this.warenuebersichtView.zeigeFehlermeldungsfensterAn(
					"Unbekannter Fehler beim Lesen von " + " Sporthallen!");
			}
		}

		
		
}
