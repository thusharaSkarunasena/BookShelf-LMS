package org.sahurdayathra.BookShelfLMS.controller;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXPasswordField;
import com.jfoenix.controls.JFXTextField;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.sahurdayathra.BookShelfLMS.business.BOFactory;
import org.sahurdayathra.BookShelfLMS.business.custom.LogInBO;
import org.sahurdayathra.BookShelfLMS.dto.UserDTO;
import org.sahurdayathra.BookShelfLMS.scene.SceneFactory;
import org.sahurdayathra.BookShelfLMS.util.ThreadUtil;

/**
 * FXML Controller class
 *
 * @author Thushara Supun
 */
public class LogInController implements Initializable {

    @FXML
    private AnchorPane logInAnchPane;
    @FXML
    private JFXTextField usernameTF;
    @FXML
    private JFXPasswordField passwordPF;
    @FXML
    private Label errorMessageLbl;
    @FXML
    private JFXButton logInBtn;

    private static final Logger LOGGER = LogManager.getLogger(LogInController.class);

    public static String loggedDateTime;

    public static UserDTO loggedUser;

    LogInBO logInBO = (LogInBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.LOGIN);

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        try {
            boolean result = logInBO.initializeDBTables();
            if (!result) {
                Alert alert = new Alert(
                        Alert.AlertType.ERROR,
                        " Failed to Initialize the Data Base Tables."
                        + "\n\n Please Contact Developer of this System to Resolve this Error."
                        + "\n Visit 'Help' or 'About' for More Details...",
                        ButtonType.OK
                );
                alert.setTitle("Initialization Failed!");
                alert.show();
            }
        } catch (Exception ex) {
            logException(ex);
        }

    }

    @FXML
    private void usernameTF_onAction(ActionEvent event) {
        passwordPF.requestFocus();
    }

    @FXML
    private void passwordPF_onAction(ActionEvent event) {
        logInBtn.fire();
    }

    @FXML
    private void logInBtn_onAction(ActionEvent event) {
        try {

            String username = usernameTF.getText();
            String password = passwordPF.getText();

            UserDTO userDTO = logInBO.getLoggedUser(username, password);

            if (userDTO != null) {
                usernameTF.setText("");
                passwordPF.setText("");
                errorMessageLbl.setText("");

                loggedDateTime = new SimpleDateFormat("dd-MM-yyyy   HH:mm:ss").format(Calendar.getInstance().getTime());
                loggedUser = userDTO;

                LOGGER.info("User '" + userDTO.getName() + "' Logged In.");

                Scene scene = SceneFactory.getInstance().getScene(SceneFactory.SceneTypes.MAIN_DASH);
                Stage stage = (Stage) this.logInAnchPane.getScene().getWindow();
                stage.setScene(scene);
                stage.centerOnScreen();
                stage.show();
            } else {
                usernameTF.setText("");
                passwordPF.setText("");
                errorMessageLbl.setText("The Username or Password you \n entered  is incorrect.");
            }

            usernameTF.requestFocus();

        } catch (Exception ex) {
            logException(ex);
        }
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
