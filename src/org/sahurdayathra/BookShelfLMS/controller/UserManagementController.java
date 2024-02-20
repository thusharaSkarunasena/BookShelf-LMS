package org.sahurdayathra.BookShelfLMS.controller;

import com.jfoenix.controls.JFXButton;
import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.URL;
import java.util.ArrayList;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.animation.TranslateTransition;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;
import javafx.util.Duration;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.sahurdayathra.BookShelfLMS.business.BOFactory;
import org.sahurdayathra.BookShelfLMS.business.custom.BorrowBO;
import org.sahurdayathra.BookShelfLMS.business.custom.UserBO;
import org.sahurdayathra.BookShelfLMS.dto.BorrowDTO;
import org.sahurdayathra.BookShelfLMS.dto.UserDTO;
import org.sahurdayathra.BookShelfLMS.scene.SceneFactory;
import org.sahurdayathra.BookShelfLMS.util.TaskTimerUtil;
import org.sahurdayathra.BookShelfLMS.util.ThreadUtil;
import org.sahurdayathra.BookShelfLMS.view.util.tblmodel.UserTM;

/**
 * FXML Controller class
 *
 * @author Thushara Supun
 */
public class UserManagementController implements Initializable {

    @FXML
    private AnchorPane userManagementAnchPane;
    @FXML
    private HBox homeHBox;
    @FXML
    private HBox viewMoreHBox;
    @FXML
    private HBox helpHBox;
    @FXML
    private JFXTextField nameTF;
    @FXML
    private JFXTextField userIDTF;
    @FXML
    private JFXTextField usernameTF;
    @FXML
    private JFXTextField passwordTF;
    @FXML
    private TextField searchBoxTF;
    @FXML
    private Label countLbl;
    @FXML
    private TableView<UserTM> userDetailsTbl;
    @FXML
    private Pane btnPane;
    @FXML
    private JFXButton newBtn;
    @FXML
    private JFXButton saveBtn;
    @FXML
    private JFXButton updateBtn;
    @FXML
    private JFXButton deleteBtn;
    @FXML
    private JFXComboBox<String> stateComBox;

    private static final Logger LOGGER = LogManager.getLogger(UserManagementController.class);

    private TaskTimerUtil taskTimerUtil = new TaskTimerUtil();

    ObservableList<UserTM> userTMs;

    UserBO userBO = (UserBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.USER);
    BorrowBO borrowBO = (BorrowBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.BORROW);

    private Boolean isUserDetailsTblDataChanged = true;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        userDetailsTbl.getColumns().get(0).setStyle("-fx-alignment:center");
        userDetailsTbl.getColumns().get(1).setStyle("-fx-alignment:center");
        userDetailsTbl.getColumns().get(2).setStyle("-fx-alignment:center");
        userDetailsTbl.getColumns().get(3).setStyle("-fx-alignment:center");
        userDetailsTbl.getColumns().get(4).setStyle("-fx-alignment:center");
        userDetailsTbl.getColumns().get(0).setCellValueFactory(new PropertyValueFactory<>("userID"));
        userDetailsTbl.getColumns().get(1).setCellValueFactory(new PropertyValueFactory<>("name"));
        userDetailsTbl.getColumns().get(2).setCellValueFactory(new PropertyValueFactory<>("username"));
        userDetailsTbl.getColumns().get(3).setCellValueFactory(new PropertyValueFactory<>("password"));
        userDetailsTbl.getColumns().get(4).setCellValueFactory(new PropertyValueFactory<>("state"));

        newBtn.fire();
    }

    @FXML
    private void homeHBox_onMouseClicked(MouseEvent event) {
        try {
            Scene scene = SceneFactory.getInstance().getSingletonScene(SceneFactory.SceneTypes.MAIN_DASH);
            Stage stage = (Stage) this.userManagementAnchPane.getScene().getWindow();
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();

            TranslateTransition trans = new TranslateTransition(Duration.millis(300), scene.getRoot());
            trans.setFromX(+scene.getHeight());
            trans.setToX(0);
            trans.play();
        } catch (IOException ex) {
            logException(ex);
        }
    }

    @FXML
    private void viewMoreHBox_onMouseClicked(MouseEvent event) {
        try {
            if (!MainDashController.isShownViewMoreWindow) {
                MainDashController.isShownViewMoreWindow = true;
                Scene scene = SceneFactory.getInstance().getSingletonScene(SceneFactory.SceneTypes.VIEW_MORE);
                Stage stage = new Stage();
                stage.setScene(scene);
                stage.setTitle("View More");
                stage.getIcons().add(new Image("org/sahurdayathra/BookShelfLMS/asset/BookShelf_png.png"));
                stage.setResizable(false);
                stage.centerOnScreen();
                stage.initOwner(userManagementAnchPane.getScene().getWindow());
                stage.setOnCloseRequest((WindowEvent wEvent) -> {
                    MainDashController.isShownViewMoreWindow = false;
                });
                stage.show();

                TranslateTransition trans = new TranslateTransition(Duration.millis(350), scene.getRoot());
                trans.setFromY(-scene.getHeight());
                trans.setToY(0);
                trans.play();
            }
        } catch (IOException ex) {
            logException(ex);
        }
    }

    @FXML
    private void helpHBox_onMouseClicked(MouseEvent event) {
        try {
            if (!MainDashController.isShownHelpWindow) {
                MainDashController.isShownHelpWindow = true;
                Scene scene = SceneFactory.getInstance().getSingletonScene(SceneFactory.SceneTypes.HELP);
                Stage stage = new Stage();
                stage.setScene(scene);
                stage.setTitle("Help");
                stage.getIcons().add(new Image("org/sahurdayathra/BookShelfLMS/asset/BookShelf_png.png"));
                stage.setResizable(false);
                stage.centerOnScreen();
                stage.initOwner(userManagementAnchPane.getScene().getWindow());
                stage.setOnCloseRequest((WindowEvent wEvent) -> {
                    MainDashController.isShownHelpWindow = false;
                });
                stage.show();

                TranslateTransition trans = new TranslateTransition(Duration.millis(300), scene.getRoot());
                trans.setFromY(-scene.getHeight());
                trans.setToY(0);
                trans.play();
            }
        } catch (IOException ex) {
            logException(ex);
        }
    }

    private void generateNextUserID() {
        ThreadUtil.executeTaskOnSeperateThread(() -> {
            taskTimerUtil.startTaskTimer(() -> {
                try {
                    String userID = userBO.getNextUserID();
                    ThreadUtil.executeTaskOnUiThread(() -> {
                        userIDTF.setText(userID);
                    });
                } catch (Exception ex) {
                    logException(ex);
                }
            }, taskTimerUtil.TASK_DELAY_MILLS_MEDIUM);
        });
    }

    private void loadComboBox() {
        ThreadUtil.executeTaskOnUiThread(() -> {
            stateComBox.getItems().clear();
            stateComBox.getItems().addAll("Local", "Admin");
        });
    }

    private void loadAllUserDetails() {
        if (isUserDetailsTblDataChanged) {
            setUserDetailsTblLoadingStatus();

            ThreadUtil.executeTaskOnSeperateThread(() -> {
                taskTimerUtil.startTaskTimer(() -> {
                    try {
                        ArrayList<UserDTO> userDTOs = userBO.getAllUsers();
                        loadUserDetailsTbl(userDTOs);
                    } catch (Exception ex) {
                        logException(ex);
                    }
                }, TaskTimerUtil.TASK_DELAY_MILLS_SHORT);
            });

            isUserDetailsTblDataChanged = false;
        }
    }

    @FXML
    private void nameTF_onAction(ActionEvent event) {
        String name = nameTF.getText();
        boolean matches = name.matches("[a-z A-Z 0-9 . \\s]{3,}");
        if (matches) {
            usernameTF.requestFocus();
        } else {
            new Alert(
                    Alert.AlertType.ERROR,
                    "Oops... Something Wrong in Name.",
                    ButtonType.OK
            ).show();
            nameTF.requestFocus();
            nameTF.selectAll();
        }
    }

    @FXML
    private void usernameTF_onAction(ActionEvent event) {
        String username = usernameTF.getText();
        boolean matches = username.matches("[a-z A-Z 0-9 ! @ # $ % ^ & * ( ) - _ < > : , ; ' / + ~ ` . \\s]{3,}");
        if (matches) {
            passwordTF.requestFocus();
        } else {
            new Alert(
                    Alert.AlertType.ERROR,
                    "Oops... Something Wrong in Username.",
                    ButtonType.OK
            ).show();
            usernameTF.requestFocus();
            usernameTF.selectAll();
        }
    }

    @FXML
    private void passwordTF_onAction(ActionEvent event) {
        String password = passwordTF.getText();
        boolean matches = password.matches("[a-z A-Z 0-9 ! @ # $ % ^ & * ( ) - _ < > : , ; ' / + ~ ` . \\s]{3,}");
        if (matches) {
            stateComBox.requestFocus();
            stateComBox.show();
        } else {
            new Alert(
                    Alert.AlertType.ERROR,
                    "Oops... Something Wrong in Password.",
                    ButtonType.OK
            ).show();
            passwordTF.requestFocus();
            passwordTF.selectAll();
        }
    }

    @FXML
    private void searchBoxTF_onMouseClicked(MouseEvent event) {
        searchBoxTF.selectAll();
    }

    @FXML
    private void searchBoxTF_onKeyReleased(KeyEvent event) {
        if (!searchBoxTF.getText().equals("") || isUserDetailsTblDataChanged) {
            setUserDetailsTblLoadingStatus();
        }

        ThreadUtil.executeTaskOnSeperateThread(() -> {
            taskTimerUtil.startTaskTimer(() -> {
                try {
                    if (searchBoxTF.getText() == null) {
                        loadAllUserDetails();
                    } else {
                        if (searchBoxTF.getText().equals("")) {
                            if (isUserDetailsTblDataChanged) {
                                loadAllUserDetails();
                            }
                        } else {
                            String searchText = searchBoxTF.getText();

                            ArrayList<UserDTO> userDTOs = userBO.searchUser(searchText);

                            ThreadUtil.executeTaskOnUiThread(() -> {
                                if (userDTOs.isEmpty()) {
                                    searchBoxTF.setStyle("-fx-text-fill: #D91022");
                                } else {
                                    searchBoxTF.setStyle("-fx-text-fill: #000000");
                                }
                            });

                            loadUserDetailsTbl(userDTOs);

                            isUserDetailsTblDataChanged = true;
                        }
                    }
                } catch (Exception ex) {
                    logException(ex);
                }
            }, taskTimerUtil.TASK_DELAY_MILLS_LONG);
        });
    }

    @FXML
    private void userDetailsTbl_onMouseClicked(MouseEvent event) {
        ThreadUtil.executeTaskOnSeperateThread(() -> {
            taskTimerUtil.startTaskTimer(() -> {
                try {
                    UserTM userTM = userDetailsTbl.getSelectionModel().getSelectedItem();

                    if (userTM != null) {

                        String userID = userTM.getUserID();

                        UserDTO userDTO = userBO.getUser(userID);

                        ThreadUtil.executeTaskOnUiThread(() -> {
                            userIDTF.setText(userDTO.getUserID());
                            nameTF.setText(userDTO.getName());
                            usernameTF.setText(userDTO.getUsername());
                            passwordTF.setText(userDTO.getPassword());
                            stateComBox.setValue(userDTO.getState());

                            newBtn.setDisable(false);
                            saveBtn.setDisable(true);
                            updateBtn.setDisable(false);
                            deleteBtn.setDisable(false);
                        });

                    }
                } catch (Exception ex) {
                    logException(ex);
                }
            }, taskTimerUtil.TASK_DELAY_MILLS_SHORT);
        });
    }

    @FXML
    private void newBtn_onAction(ActionEvent event) {

        ThreadUtil.executeTaskOnUiThread(() -> {
            nameTF.setText("");
            usernameTF.setText("");
            passwordTF.setText("");
            stateComBox.setValue("");

            searchBoxTF.setText("");

            newBtn.setDisable(false);
            saveBtn.setDisable(false);
            updateBtn.setDisable(true);
            deleteBtn.setDisable(true);
        });

        generateNextUserID();
        loadComboBox();
        loadAllUserDetails();

        nameTF.requestFocus();

    }

    @FXML
    private void saveBtn_onAction(ActionEvent event) {

        ThreadUtil.executeTaskOnUiThread(() -> {

            boolean isAlreadyHave = false;

            userTMs = userDetailsTbl.getItems();

            for (UserTM utm : userTMs) {
                if (utm.getUserID().equals(userIDTF.getText()) | utm.getName().equals(nameTF.getText())) {
                    isAlreadyHave = true;
                    break;
                } else if (utm.getUsername().equals(usernameTF.getText()) & utm.getPassword().equals(passwordTF.getText())) {
                    isAlreadyHave = true;
                    break;
                }
            }

            if (isAlreadyHave) {
                new Alert(
                        Alert.AlertType.ERROR,
                        "The user you are going to save is already in user table.",
                        ButtonType.OK
                ).show();
            } else {
                try {

                    String userID = userIDTF.getText();
                    String name = nameTF.getText();
                    String username = usernameTF.getText();
                    String password = passwordTF.getText();
                    String state = stateComBox.getValue().toLowerCase();

                    UserDTO userDTO = new UserDTO(
                            userID,
                            name,
                            username,
                            password,
                            state
                    );

                    boolean result = false;

                    if (isValidTextFields()) {
                        result = userBO.saveUser(userDTO);
                    }

                    if (result) {
                        new Alert(
                                Alert.AlertType.INFORMATION,
                                "User '" + userDTO.getUserID() + "' has been Saved Successfully.",
                                ButtonType.OK
                        ).show();
                        isUserDetailsTblDataChanged = true;
                        newBtn.fire();
                    } else {
                        new Alert(
                                Alert.AlertType.ERROR,
                                "Failed to Save the User '" + userDTO.getUserID() + "'.",
                                ButtonType.OK
                        ).show();
                    }

                } catch (Exception ex) {
                    logException(ex);
                }
            }

        });

    }

    @FXML
    private void updateBtn_onAction(ActionEvent event) {

        ThreadUtil.executeTaskOnUiThread(() -> {

            boolean isAlreadyHave = false;

            userTMs = userDetailsTbl.getItems();

            for (UserTM utm : userTMs) {
                if (utm.getUserID().equals(userIDTF.getText()) | utm.getName().equals(nameTF.getText())) {
                    isAlreadyHave = true;
                    break;
                } else if (utm.getUsername().equals(usernameTF.getText()) & utm.getPassword().equals(passwordTF.getText())) {
                    isAlreadyHave = true;
                    break;
                }
            }

            if (!isAlreadyHave) {
                new Alert(
                        Alert.AlertType.ERROR,
                        "The user you are going to update is not avilable in user table.",
                        ButtonType.OK
                ).show();
            } else {
                try {

                    String userID = userIDTF.getText();
                    String name = nameTF.getText();
                    String username = usernameTF.getText();
                    String password = passwordTF.getText();
                    String state = stateComBox.getValue().toLowerCase();

                    UserDTO userDTO = new UserDTO(
                            userID,
                            name,
                            username,
                            password,
                            state
                    );

                    boolean result = false;

                    if (isValidTextFields()) {

                        Alert alert = new Alert(
                                Alert.AlertType.CONFIRMATION,
                                "Are You Sure to Update User " + userDTO.getUserID() + " ?",
                                ButtonType.OK,
                                ButtonType.NO
                        );
                        alert.setTitle("Update ?");
                        Button yesButton = (Button) alert.getDialogPane().lookupButton(ButtonType.OK);
                        yesButton.setDefaultButton(false);
                        Button noButton = (Button) alert.getDialogPane().lookupButton(ButtonType.NO);
                        noButton.setDefaultButton(true);
                        Optional<ButtonType> action = alert.showAndWait();

                        if (action.get() == ButtonType.OK) {
                            result = userBO.updateUser(userDTO);

                            if (result) {
                                if (LogInController.loggedUser.getUserID().equals(userDTO.getUserID())) {
                                    new Alert(
                                            Alert.AlertType.INFORMATION,
                                            "User '" + userDTO.getUserID() + "' has been Updated Successfully.",
                                            ButtonType.OK
                                    ).showAndWait();

                                    MainDashController.isFirstTime = true;

                                    Scene scene = SceneFactory.getInstance().getNewScene(SceneFactory.SceneTypes.LOGIN);
                                    Stage stage = (Stage) this.userManagementAnchPane.getScene().getWindow();
                                    stage.setScene(scene);
                                    stage.centerOnScreen();
                                    stage.show();

                                    TranslateTransition trans = new TranslateTransition(Duration.millis(300), scene.getRoot());
                                    trans.setFromY(-scene.getHeight());
                                    trans.setToY(0);
                                    trans.play();
                                } else {
                                    new Alert(
                                            Alert.AlertType.INFORMATION,
                                            "User '" + userDTO.getUserID() + "' has been Updated Successfully.",
                                            ButtonType.OK
                                    ).show();
                                    isUserDetailsTblDataChanged = true;
                                    newBtn.fire();
                                }
                            } else {
                                new Alert(
                                        Alert.AlertType.ERROR,
                                        "Failed to Update the User '" + userDTO.getUserID() + "'.",
                                        ButtonType.OK
                                ).show();
                            }
                        }

                    }

                } catch (Exception ex) {
                    logException(ex);
                }
            }

        });

    }

    private boolean isValidTextFields() {

        String userID = userIDTF.getText();
        String name = nameTF.getText();
        String username = usernameTF.getText();
        String password = passwordTF.getText();

        boolean matches1 = userID.matches("USR[.]{1}[0-9]{4}");
        boolean matches2 = name.matches("[a-z A-Z 0-9 . \\s]{3,}");
        boolean matches3 = username.matches("[a-z A-Z 0-9 ! @ # $ % ^ & * ( ) - _ < > : , ; ' / + ~ ` . \\s]{3,}");
        boolean matches4 = password.matches("[a-z A-Z 0-9 ! @ # $ % ^ & * ( ) - _ < > : , ; ' / + ~ ` . \\s]{3,}");

        boolean isValidTextFields = false;

        if (matches1) {
            if (matches2) {
                if (matches3) {
                    if (matches4) {
                        if (!stateComBox.getValue().isEmpty()) {
                            isValidTextFields = true;
                        } else {
                            new Alert(
                                    Alert.AlertType.ERROR,
                                    "Oops... Something Wrong in User State.",
                                    ButtonType.OK
                            ).show();
                            stateComBox.requestFocus();
                            stateComBox.show();
                        }
                    } else {
                        new Alert(
                                Alert.AlertType.ERROR,
                                "Oops... Something Wrong in Password.",
                                ButtonType.OK
                        ).show();
                        passwordTF.requestFocus();
                        passwordTF.selectAll();
                    }
                } else {
                    new Alert(
                            Alert.AlertType.ERROR,
                            "Oops... Something Wrong in Username.",
                            ButtonType.OK
                    ).show();
                    usernameTF.requestFocus();
                    usernameTF.selectAll();
                }
            } else {
                new Alert(
                        Alert.AlertType.ERROR,
                        "Oops... Something Wrong in Name.",
                        ButtonType.OK
                ).show();
                nameTF.requestFocus();
                nameTF.selectAll();
            }
        } else {
            new Alert(
                    Alert.AlertType.ERROR,
                    "Oops... Something Wrong in User ID.",
                    ButtonType.OK
            ).show();
            newBtn.fire();
        }

        return isValidTextFields;

    }

    @FXML
    private void deleteBtn_onAction(ActionEvent event) {

        ThreadUtil.executeTaskOnUiThread(() -> {

            boolean isAlreadyHave = false;

            userTMs = userDetailsTbl.getItems();

            for (UserTM utm : userTMs) {
                if (utm.getUserID().equals(userIDTF.getText()) | utm.getName().equals(nameTF.getText())) {
                    isAlreadyHave = true;
                    break;
                } else if (utm.getUsername().equals(usernameTF.getText()) & utm.getPassword().equals(passwordTF.getText())) {
                    isAlreadyHave = true;
                    break;
                }
            }

            if (!isAlreadyHave) {
                new Alert(
                        Alert.AlertType.ERROR,
                        "The user you are going to delete is not avilable in user table.",
                        ButtonType.OK
                ).show();
            } else {
                try {

                    String userID = userIDTF.getText();
                    boolean matches = userID.matches("USR[.]{1}[0-9]{4}");

                    boolean result = false;

                    if (matches) {

                        Alert alert = new Alert(
                                Alert.AlertType.CONFIRMATION,
                                "Are You Sure to Delete User " + userID + " ?",
                                ButtonType.OK,
                                ButtonType.NO
                        );
                        alert.setTitle("Delete ?");
                        Button yesButton = (Button) alert.getDialogPane().lookupButton(ButtonType.OK);
                        yesButton.setDefaultButton(false);
                        Button noButton = (Button) alert.getDialogPane().lookupButton(ButtonType.NO);
                        noButton.setDefaultButton(true);
                        Optional<ButtonType> action = alert.showAndWait();

                        if (action.get() == ButtonType.OK) {

                            boolean isAlreadyUsed = false;

                            ArrayList<BorrowDTO> borrowDTOs = borrowBO.getAllBorrows();

                            for (BorrowDTO bdto : borrowDTOs) {
                                if (bdto.getUserID().equals(userID)) {
                                    isAlreadyUsed = true;
                                    break;
                                }
                            }

                            if (isAlreadyUsed) {
                                new Alert(
                                        Alert.AlertType.ERROR,
                                        "Sorry, You can't Delete this Already Used User '" + userID + "'",
                                        ButtonType.OK
                                ).show();
                            } else {
                                result = userBO.deleteUser(userID);

                                if (result) {
                                    if (LogInController.loggedUser.getUserID().equals(userID)) {
                                        new Alert(
                                                Alert.AlertType.INFORMATION,
                                                "User '" + userID + "' has been Deleted Successfully.",
                                                ButtonType.OK
                                        ).showAndWait();

                                        if (LogInController.loggedUser.getUserID().equals(userID)) {
                                            MainDashController.isFirstTime = true;

                                            Scene scene = SceneFactory.getInstance().getNewScene(SceneFactory.SceneTypes.LOGIN);
                                            Stage stage = (Stage) this.userManagementAnchPane.getScene().getWindow();
                                            stage.setScene(scene);
                                            stage.centerOnScreen();
                                            stage.show();

                                            TranslateTransition trans = new TranslateTransition(Duration.millis(300), scene.getRoot());
                                            trans.setFromY(-scene.getHeight());
                                            trans.setToY(0);
                                            trans.play();
                                        }
                                    } else {
                                        new Alert(
                                                Alert.AlertType.INFORMATION,
                                                "User '" + userID + "' has been Deleted Successfully.",
                                                ButtonType.OK
                                        ).show();
                                        isUserDetailsTblDataChanged = true;
                                        newBtn.fire();
                                    }
                                } else {
                                    new Alert(
                                            Alert.AlertType.ERROR,
                                            "Failed to Delete the User '" + userID + "'.",
                                            ButtonType.OK
                                    ).show();
                                }
                            }

                        }

                    }

                } catch (Exception ex) {
                    logException(ex);
                }
            }

        });

    }

    private void setUserDetailsTblLoadingStatus() {
        ThreadUtil.executeTaskOnUiThread(() -> {
            try {
                countLbl.setText("loading");

                userDetailsTbl.getItems().clear();

                StackPane stackPane = new StackPane();
                Label label = new Label("Loading...");
                label.setStyle("-fx-font-size: 15pt; -fx-font-weight: bold;");
                stackPane.getChildren().add(label);
                userDetailsTbl.setPlaceholder(stackPane);
            } catch (Exception ex) {
                logException(ex);
            }
        });
    }

    private void loadUserDetailsTbl(ArrayList<UserDTO> userDTOs) {
        ThreadUtil.executeTaskOnUiThread(() -> {
            try {
                if (userDTOs.isEmpty()) {
                    countLbl.setText("0");

                    StackPane stackPane = new StackPane();
                    Label label = new Label("No Data");
                    label.setStyle("-fx-font-size: 15pt; -fx-font-weight: bold;");
                    stackPane.getChildren().add(label);
                    userDetailsTbl.setPlaceholder(stackPane);
                } else {
                    countLbl.setText(Integer.toString(userDTOs.size()));

                    userTMs = userDetailsTbl.getItems();
                    userDetailsTbl.getItems().clear();

                    userTMs.removeAll(userTMs);
                    userTMs.clear();

                    for (UserDTO userDTO : userDTOs) {
                        userTMs.add(new UserTM(
                                userDTO.getUserID(),
                                userDTO.getName(),
                                userDTO.getUsername(),
                                userDTO.getPassword(),
                                userDTO.getState()
                        ));
                    }

                    userDetailsTbl.setPlaceholder(null);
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
