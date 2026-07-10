package com.habittracker;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class trackHabitsController {
    @FXML
    private Label habitsLabel;

    @FXML 
    private void initialize() {
        habitsLabel.setText(getHabits());
    }

    private String getHabits() {
      File myObj = new File("C:\\Users\\Molly\\Documents\\Personal Projects\\habit-tracker\\habit-tracker\\src\\habittracker\\src\\main\\java\\com\\habittracker\\habits.txt");
      String output = "";
      try (Scanner myReader = new Scanner(myObj)) {
        while (myReader.hasNextLine()) {
          String data = myReader.nextLine();
          output += data + "\n";
        }
      } catch (FileNotFoundException e) {
          System.out.println("An error occurred.");
        e.printStackTrace();
      }
      return output;
}  

    @FXML
    private void switchToPrimary() throws Exception {
        App.setRoot("primary");
    }
    
}
