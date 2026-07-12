package com.habittracker;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;

import javafx.util.Pair;

public class trackHabitsController {

    ArrayList<Pair <String, CheckBox>> tracking = new ArrayList<Pair <String, CheckBox>>();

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
                CheckBox habitCheckBox = new CheckBox();
                habitBox.getChildren().addAll(habitLabel, habitCheckBox);
                habitsContainer.getChildren().add(habitBox);
                tracking.add(new Pair<>(habit, habitCheckBox));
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
        String filepath = ("C:\\Users\\Molly\\Documents\\Personal Projects\\habit-tracker\\habit-tracker\\src\\habittracker\\src\\main\\java\\com\\habittracker\\habittracking.txt");
        for (Pair<String, CheckBox> pair : tracking) {
            String habit = pair.getKey();
            CheckBox checkBox = pair.getValue();
            if (checkBox.isSelected()) {
                try (BufferedWriter bw = new BufferedWriter(new FileWriter(filepath, true))) {
                    bw.write(habit + "," + java.time.LocalDate.now().toString());
                    bw.newLine();
                    bw.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        App.setRoot("primary");
    }
    
}
