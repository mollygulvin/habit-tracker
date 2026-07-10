package com.habittracker;

import java.io.IOException;
import javafx.fxml.FXML;                                                    

public class PrimaryController {

    @FXML
    private void switchToAddHabit() throws IOException {
        App.setRoot("secondary");
    }

    @FXML
    private void switchToViewHabits() throws IOException {
        App.setRoot("view-habits");
    }

    @FXML
    private void switchToTrackHabits() throws IOException {
        App.setRoot("track-habits");
    }

}
