package business.MoebelstueckGardiene;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import business.Moebelstueck.Moebelstueck;
import business.Moebelstueck.MoebelstueckModel;

import ownUtil.Observable;
import ownUtil.Observer;


public class GardineModel implements Observable{
	ArrayList<Observer> liste = new ArrayList<>(); 
	private  ArrayList<Gardine> gardine = new ArrayList<Gardine>();
	private static GardineModel gardineModel;

	private GardineModel () {
		
	}
	public void addGardiene(Gardine gardine) {
		this.gardine.add(gardine); 
		notifyObserver();
	}
	
	
	public ArrayList<Gardine> getGardine() {
		return gardine;
	}
	public void leseGardineAusCsvDatei() throws IOException {
			BufferedReader ein = new BufferedReader( new FileReader("Gardine.csv"));
	 		ArrayList<Gardine> ergebnis = new ArrayList<>(); 
			String zeileStr = ein.readLine();
			while(zeileStr != null) {
				String[] zeile = zeileStr.split(";");
	           		ergebnis.add( 
					new Gardine(zeile[0], zeile[1], zeile[2]));
	           		zeileStr = ein.readLine();
			}    
	 		ein.close();
	 		this.gardine = ergebnis;
	 	}

	
	public static GardineModel getInstance() {
		if(gardineModel == null) {
			gardineModel = new GardineModel(); 
		}return gardineModel;
	}
	

	public void addObserver(Observer obs) {
		liste.add(obs); 
		
	}

	public void removeObserver(Observer obs) {
		liste.remove(obs); 
		
	}
	
	public void notifyObserver() {
		for (Observer obs: liste) {
			obs.update();
		}
	}

	


}
