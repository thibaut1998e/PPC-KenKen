package sudoku;


import javafx.scene.control.TextField;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JTextField;

import javafx.application.Application;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;


public class IHM extends Application{



	public static void main(String[] args) {
		Application.launch(IHM.class, args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		// TODO Auto-generated method stub
		final TextField[][] matrixTextField = new TextField[9][9];
		GridPane pane = new GridPane();
		for (int i=0;i<9;i++) {
			for (int j=0;j<9;j++) {
				TextField tf = new TextField();
				tf.setMaxSize(25,1);
				matrixTextField[i][j] = tf;
				pane.add(matrixTextField[i][j], j, i);
			}
			
		}
		
		Button b = new Button("Valider");	
		b.setOnAction (new EventHandler<ActionEvent> () {
	         @Override
	         public void handle (ActionEvent event) {
	            List<int[]> valeurs = new ArrayList<int[]>();
	            for (int i=0;i<9;i++) {
	            	for (int j =0; j<9;j++) {
	            		String str = matrixTextField[i][j].getText();
	            		if (!str.equals("")) {
	            			int[] v = new int[3]; v[0]=i; v[1]=j; v[2] = Integer.parseInt(str); 
	            			valeurs.add(v);
	            		}
	            	}
	            }
	            Sudoku sudok = new Sudoku(valeurs);
	            System.out.println(sudok.resolve());
	         }
	      }) ;
		pane.add(b, 9, 9);
		Scene scene = new Scene (pane) ;
		primaryStage.setScene (scene) ;
		primaryStage.setTitle ("SudokuIHM") ;
		
	    primaryStage.show () ;
		
		
	}
}	

