package org.sahurdayathra.BookShelfLMS.controller;

import com.jfoenix.controls.JFXButton;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.util.ResourceBundle;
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
import org.sahurdayathra.BookShelfLMS.util.ThreadUtil;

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

        backupStatusLbl.setText("Click 'Backup Now' Button.");
    }

    @FXML
    void backupNowBtn_onAction(ActionEvent event) {
        ThreadUtil.executeTaskOnSeperateThread(() -> {
            try {
                ThreadUtil.executeTaskOnUiThread(() -> {
                    backupStatusLbl.setText("Backing Up...");
                });

                Boolean status = BackupUtil.backupMySQLDatabase();

                if (status) {
                    String successMessage = "Backup completed.";
                    ThreadUtil.executeTaskOnUiThread(() -> {
                        backupStatusLbl.setText(successMessage);
                    });
                    LOGGER.info(successMessage);
                } else {
                    String failedMessage = "Backup failed.";
                    ThreadUtil.executeTaskOnUiThread(() -> {
                        backupStatusLbl.setText(failedMessage);
                    });
                    LOGGER.info(failedMessage);
                }
            } catch (Exception ex) {
                logException(ex);
            }
        });
    }

    private void logException(Exception ex) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        ex.printStackTrace(pw);

        String message = ex.getMessage() == null ? ex.toString() : ex.toString() + " : " + ex.getMessage();
        String stackTrace = sw.toString();

        LOGGER.error(message);
        LOGGER.debug(stackTrace);

        ThreadUtil.executeTaskOnUiThread(() -> {
            Alert alert = new Alert(
                    Alert.AlertType.ERROR,
                    message
                    + "\n\n Please Contact Developer of this System to Resolve this Error."
                    + "\n Visit 'Help' or 'About' for More Details..."
                    + "", ButtonType.OK
            );
            alert.setTitle("A Exception has Occured!");
            alert.show();
        });
    }

}
