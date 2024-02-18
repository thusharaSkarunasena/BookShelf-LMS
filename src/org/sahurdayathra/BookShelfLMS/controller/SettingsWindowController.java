package org.sahurdayathra.BookShelfLMS.controller;

import com.jfoenix.controls.JFXButton;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.sahurdayathra.BookShelfLMS.util.BackupUtil;

/**
 * FXML Controller class
 *
 * @author Thushara Supun
 */
public class SettingsWindowController implements Initializable {

    @FXML
    private AnchorPane settingsWindowAnchPane;

    @FXML
    private JFXButton backupNowBtn;

    @FXML
    private Label backupStatusLbl;

    private static final Logger LOGGER = LogManager.getLogger(SettingsWindowController.class);

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        System.gc();

        backupStatusLbl.setText("Click 'Backup Now' Button.");
    }

    @FXML
    void backupNowBtn_onAction(ActionEvent event) {
        new Thread(() -> {
            try {
                Platform.runLater(() -> {
                    backupStatusLbl.setText("Backing Up...");
                });

                Boolean status = BackupUtil.backupMySQLDatabase();

                if (status) {
                    String successMessage = "Backup completed.";
                    Platform.runLater(() -> {
                        backupStatusLbl.setText(successMessage);
                    });
                    LOGGER.info(successMessage);
                } else {
                    String failedMessage = "Backup failed.";
                    Platform.runLater(() -> {
                        backupStatusLbl.setText(failedMessage);
                    });
                    LOGGER.info(failedMessage);
                }
            } catch (Exception ex) {
                logException(ex);
            }
        }).start();
    }

    private void logException(Exception ex) {
        LOGGER.error(ex);

        Platform.runLater(() -> {
            Alert alert = new Alert(
                    Alert.AlertType.ERROR,
                    ex.toString()
                    + "\n\n Please Contact Developer of this System to Resolve this Error."
                    + "\n Visit 'Help' or 'About' for More Details..."
                    + "", ButtonType.OK
            );
            alert.setTitle("A Exception has Occured!");
            alert.show();
        });
    }

}
