package com.habittracker;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;

public class trackHabitsController {

    @FXML
    private FlowPane habitsContainer;

    @FXML
    private Label dateLabel;

    @FXML 
    private void initialize() {
        habitsContainer.getChildren().clear();
        String[] habits = getHabits().split("\n");
        for (String habit : habits) {
            if (!habit.trim().isEmpty()) {
                Label habitLabel = new Label(habit);
                HBox habitBox = new HBox(10);
                habitBox.getChildren().addAll(habitLabel, new CheckBox());
                habitsContainer.getChildren().add(habitBox);
            }
        }
        dateLabel.setText("Today's Date: " + java.time.LocalDate.now());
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
