package Kako;

import java.util.ArrayList;

import KenKen.Case;
import KenKen.KenKen;
import KenKen.KenKenIHM;
import KenKen.SuperBouton;
import KenKen.Zone;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class FutoshokiIHM extends Application {
	private static Case[] zone; // la zone en cours
	private static ArrayList<Case[]>  zones;
	private static  int nbZones = 0;
	private static int taille = 8;
	
	public static void main(String[] args) {
		Application.launch(KenKenIHM.class, args);
	}
	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		TabPane tabpane = new TabPane();
		Tab zoneSelection = new Tab();
		Tab numberSelection = new Tab();
		zoneSelection.setText("sélection des contraintes du Futoshoki");
		numberSelection.setText("Rentrer les nombres connus");
		GridPane zoneSelectionPane = new GridPane();
		GridPane numberSelectionPane = new GridPane();
		
		 
		SuperBouton[][] matrixButton = new SuperBouton[taille][taille];
		for (int i=0; i<taille; i++) {
			for (int j=0; j<taille; j++) {
				SuperBouton b = new SuperBouton(i,j);
				b.setMinSize(40, 40);
				matrixButton[i][j] = b;
				zoneSelectionPane.add(b, j, i);
			}
		}
		
		
		Button buttonZone = new Button("Nouvelle zone");
		Button valider = new Button("Valider");
		
		buttonZone.setOnAction (new EventHandler<ActionEvent> () {
	          public void handle (ActionEvent event) {
	        	  if (nbZones == 0) {
	        		  zones = new ArrayList<Zone>();
	        	  }
	        	  if (nbZones != 0) {
	        		  
	        		  zone.setValeur(Integer.parseInt(tfRes.getText()));
	        		  zone.setOperateur(tfOperateur.getText());
	        		  zones.add(zone);
	        		  tfRes.deleteText(0, tfRes.getText().length());
	        		  tfOperateur.deleteText(0,tfOperateur.getText().length());
	        	  }
	        	  nbZones ++;
	        	  zone = new Zone();
	          }
	      }) ;
		
		for (int i=0; i<taille; i++) {
			for (int j=0; j<taille; j++) {
				final SuperBouton b = matrixButton[i][j];
				b.setOnAction (new EventHandler<ActionEvent> () {
			          public void handle (ActionEvent event) {
			        	  zone.addCase(new Case(b.getAbscisse(),b.getOrdonnee()));
			        	  b.setText(""+tfRes.getText()+tfOperateur.getText());
			        	  //System.out.println(zone.getCases().size());
			          }
			      }) ;
			}
		}
		
		valider.setOnAction (new EventHandler<ActionEvent> () {
	          public void handle (ActionEvent event) {
	        	  zone.setValeur(Integer.parseInt(tfRes.getText()));
        		  zone.setOperateur(tfOperateur.getText());
        		  zones.add(zone);
        		  KenKen kenken = new KenKen(taille, zones, new ArrayList<int[]>());
        		  kenken.resolve();
	          }
	      }) ;
		
		
		
		zoneSelectionPane.add(tfRes, taille, 0);
		zoneSelectionPane.add(tfOperateur, taille, 1);
		zoneSelectionPane.add(buttonZone, taille, 2);
		zoneSelectionPane.add(valider, taille, 3);
		
		zoneSelection.setContent(zoneSelectionPane);
		numberSelection.setContent(numberSelectionPane);
		tabpane.getTabs().add(zoneSelection);
		tabpane.getTabs().add(numberSelection);
		Scene scene = new Scene(tabpane) ;
		primaryStage.setScene (scene) ;
		primaryStage.setTitle ("KenKenIHM") ;
		
	    primaryStage.show () ;
}
}
