package org.sahurdayathra.BookShelfLMS.scene;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

/**
 *
 * @author ThusharaK
 */
public class SceneFactory {

    public enum SceneTypes {
        ABOUT,
        BOOK_CATEGORY,
        BOOK_MANAGEMENT,
        BOOK_PUBLISHER,
        DAMAGED_BOOK,
        HELP,
        ISSUE_RETURN_BOOK_MANAGEMENT,
        ISSUED_RETURNED_BOOK_MANAGEMENT,
        LOADING,
        LOGIN,
        MAIN_DASH,
        MEMBER_MANAGEMENT,
        NOTIFICATION,
        SETTINGS,
        USER_MANAGEMENT,
        USER_PROFILE,
        VIEW_MORE
    }

    private static SceneFactory sceneFactory;

    private static Scene aboutScene;
    private static Scene bookCategoryScene;
    private static Scene bookManagementScene;
    private static Scene bookPublisherScene;
    private static Scene damagedBookScene;
    private static Scene helpScene;
    private static Scene issueReturnBookManagementScene;
    private static Scene issuedReturnedBookManagementScene;
    private static Scene loadingScene;
    private static Scene loginScene;
    private static Scene mainDashScene;
    private static Scene memberManagementScene;
    private static Scene notificationScene;
    private static Scene settingsScene;
    private static Scene userManagementScene;
    private static Scene userProfileScene;
    private static Scene viewMoreScene;

    public static SceneFactory getInstance() {
        if (sceneFactory == null) {
            sceneFactory = new SceneFactory();
        }
        return sceneFactory;
    }

    public Scene getScene(SceneTypes sceneTypes) throws IOException {
        switch (sceneTypes) {
            case ABOUT:
                if (aboutScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/aboutWindow.fxml"));
                    aboutScene = new Scene(root);
                }
                return aboutScene;

            case BOOK_CATEGORY:
                if (bookCategoryScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookCategory.fxml"));
                    bookCategoryScene = new Scene(root);
                }
                return bookCategoryScene;

            case BOOK_MANAGEMENT:
                if (bookManagementScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookManagement.fxml"));
                    bookManagementScene = new Scene(root);
                }
                return bookManagementScene;

            case BOOK_PUBLISHER:
                if (bookPublisherScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookPublisher.fxml"));
                    bookPublisherScene = new Scene(root);
                }
                return bookPublisherScene;

            case DAMAGED_BOOK:
                if (damagedBookScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/damagedBook.fxml"));
                    damagedBookScene = new Scene(root);
                }
                return damagedBookScene;

            case HELP:
                if (helpScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/helpWindow.fxml"));
                    helpScene = new Scene(root);
                }
                return helpScene;

            case ISSUE_RETURN_BOOK_MANAGEMENT:
                if (issueReturnBookManagementScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/issueReturnBookManagement.fxml"));
                    issueReturnBookManagementScene = new Scene(root);
                }
                return issueReturnBookManagementScene;

            case ISSUED_RETURNED_BOOK_MANAGEMENT:
                if (issuedReturnedBookManagementScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/issuedReturnedBookManagement.fxml"));
                    issuedReturnedBookManagementScene = new Scene(root);
                }
                return issuedReturnedBookManagementScene;

            case LOADING:
                if (loadingScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/loading.fxml"));
                    loadingScene = new Scene(root);
                }
                return loadingScene;

            case LOGIN:
                if (loginScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/logIn.fxml"));
                    loginScene = new Scene(root);
                }
                return loginScene;

            case MAIN_DASH:
                if (mainDashScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/mainDash.fxml"));
                    mainDashScene = new Scene(root);
                }
                return mainDashScene;

            case MEMBER_MANAGEMENT:
                if (memberManagementScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/memberManagement.fxml"));
                    memberManagementScene = new Scene(root);
                }
                return memberManagementScene;

            case NOTIFICATION:
                if (notificationScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/notificationWindow.fxml"));
                    notificationScene = new Scene(root);
                }
                return notificationScene;

            case SETTINGS:
                if (settingsScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/settingsWindow.fxml"));
                    settingsScene = new Scene(root);
                }
                return settingsScene;

            case USER_MANAGEMENT:
                if (userManagementScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/userManagement.fxml"));
                    userManagementScene = new Scene(root);
                }
                return userManagementScene;

            case USER_PROFILE:
                if (userProfileScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/userProfileWindow.fxml"));
                    userProfileScene = new Scene(root);
                }
                return userProfileScene;

            case VIEW_MORE:
                if (viewMoreScene == null) {
                    Parent root = FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/viewMoreWindow.fxml"));
                    viewMoreScene = new Scene(root);
                }
                return viewMoreScene;

            default:
                return null;
        }
    }

}
