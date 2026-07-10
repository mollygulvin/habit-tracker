package com.habittracker;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class SecondaryController {

    @FXML 
    private TextField habitEnterField;

    @FXML
    private void submit() throws IOException {
        String filepath = ("C:\\Users\\Molly\\Documents\\Personal Projects\\habit-tracker\\habit-tracker\\src\\habittracker\\src\\main\\java\\com\\habittracker\\habits.txt");
        String input = "";
        input = habitEnterField.getText();
        FileWriter fw = new FileWriter(filepath, true);
        BufferedWriter bw = new BufferedWriter(fw);
        bw.write(input);
        bw.newLine();
        bw.close();

        App.setRoot("primary");
    }
}