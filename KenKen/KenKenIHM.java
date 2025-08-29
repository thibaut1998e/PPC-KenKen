package KenKen;

import java.util.ArrayList;
import java.util.List;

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
import sudoku.IHM;
import sudoku.Sudoku;

public class KenKenIHM extends Application {
	private static Zone zone; // la zone en cours
	private static ArrayList<Zone>  zones;
	private static  int nbZones = 0;
	private static int tailleKenKen = 8;
	
	public static void main(String[] args) {
		Application.launch(KenKenIHM.class, args);
	}
	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		TabPane tabpane = new TabPane();
		Tab zoneSelection = new Tab();
		Tab numberSelection = new Tab();
		zoneSelection.setText("sélection des zones du KenKen");
		numberSelection.setText("Rentrer les nombres connus");
		GridPane zoneSelectionPane = new GridPane();
		GridPane numberSelectionPane = new GridPane();
		
		 
		SuperBouton[][] matrixButton = new SuperBouton[tailleKenKen][tailleKenKen];
		for (int i=0; i<tailleKenKen; i++) {
			for (int j=0; j<tailleKenKen; j++) {
				SuperBouton b = new SuperBouton(i,j);
				b.setMinSize(40, 40);
				matrixButton[i][j] = b;
				zoneSelectionPane.add(b, j, i);
			}
		}
		
		final TextField tfRes = new TextField(); // textField dans lequel on rentre l'objectif de la zone (10*, 2/, 5+)
		final TextField tfOperateur = new TextField();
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
		
		for (int i=0; i<tailleKenKen; i++) {
			for (int j=0; j<tailleKenKen; j++) {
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
        		  KenKen kenken = new KenKen(tailleKenKen, zones, new ArrayList<int[]>());
        		  kenken.resolve();
	          }
	      }) ;
		
		
		
		zoneSelectionPane.add(tfRes, tailleKenKen, 0);
		zoneSelectionPane.add(tfOperateur, tailleKenKen, 1);
		zoneSelectionPane.add(buttonZone, tailleKenKen, 2);
		zoneSelectionPane.add(valider, tailleKenKen, 3);
		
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
