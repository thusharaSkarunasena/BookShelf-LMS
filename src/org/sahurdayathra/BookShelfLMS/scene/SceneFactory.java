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

    public Scene getSingletonScene(SceneTypes sceneTypes) throws IOException {
        switch (sceneTypes) {
            case ABOUT:
                if (aboutScene == null) {
                    aboutScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/aboutWindow.fxml"))
                    );
                }
                return aboutScene;

            case BOOK_CATEGORY:
                if (bookCategoryScene == null) {
                    bookCategoryScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookCategory.fxml"))
                    );
                }
                return bookCategoryScene;

            case BOOK_MANAGEMENT:
                if (bookManagementScene == null) {
                    bookManagementScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookManagement.fxml"))
                    );
                }
                return bookManagementScene;

            case BOOK_PUBLISHER:
                if (bookPublisherScene == null) {
                    bookPublisherScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookPublisher.fxml"))
                    );
                }
                return bookPublisherScene;

            case DAMAGED_BOOK:
                if (damagedBookScene == null) {
                    damagedBookScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/damagedBook.fxml"))
                    );
                }
                return damagedBookScene;

            case HELP:
                if (helpScene == null) {
                    helpScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/helpWindow.fxml"))
                    );
                }
                return helpScene;

            case ISSUE_RETURN_BOOK_MANAGEMENT:
                if (issueReturnBookManagementScene == null) {
                    issueReturnBookManagementScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/issueReturnBookManagement.fxml"))
                    );
                }
                return issueReturnBookManagementScene;

            case ISSUED_RETURNED_BOOK_MANAGEMENT:
                if (issuedReturnedBookManagementScene == null) {
                    issuedReturnedBookManagementScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/issuedReturnedBookManagement.fxml"))
                    );
                }
                return issuedReturnedBookManagementScene;

            case LOADING:
                if (loadingScene == null) {
                    loadingScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/loading.fxml"))
                    );
                }
                return loadingScene;

            case LOGIN:
                if (loginScene == null) {
                    loginScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/logIn.fxml"))
                    );
                }
                return loginScene;

            case MAIN_DASH:
                if (mainDashScene == null) {
                    mainDashScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/mainDash.fxml"))
                    );
                }
                return mainDashScene;

            case MEMBER_MANAGEMENT:
                if (memberManagementScene == null) {
                    memberManagementScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/memberManagement.fxml"))
                    );
                }
                return memberManagementScene;

            case NOTIFICATION:
                if (notificationScene == null) {
                    notificationScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/notificationWindow.fxml"))
                    );
                }
                return notificationScene;

            case SETTINGS:
                if (settingsScene == null) {
                    settingsScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/settingsWindow.fxml"))
                    );
                }
                return settingsScene;

            case USER_MANAGEMENT:
                if (userManagementScene == null) {
                    userManagementScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/userManagement.fxml"))
                    );
                }
                return userManagementScene;

            case USER_PROFILE:
                if (userProfileScene == null) {
                    userProfileScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/userProfileWindow.fxml"))
                    );
                }
                return userProfileScene;

            case VIEW_MORE:
                if (viewMoreScene == null) {
                    viewMoreScene = new Scene(
                            FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/viewMoreWindow.fxml"))
                    );
                }
                return viewMoreScene;

            default:
                return null;
        }
    }

    public Scene getNewScene(SceneTypes sceneTypes) throws IOException {
        switch (sceneTypes) {
            case ABOUT:
                aboutScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/aboutWindow.fxml"))
                );
                return aboutScene;

            case BOOK_CATEGORY:
                bookCategoryScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookCategory.fxml"))
                );
                return bookCategoryScene;

            case BOOK_MANAGEMENT:
                bookManagementScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookManagement.fxml"))
                );
                return bookManagementScene;

            case BOOK_PUBLISHER:
                bookPublisherScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/bookPublisher.fxml"))
                );
                return bookPublisherScene;

            case DAMAGED_BOOK:
                damagedBookScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/damagedBook.fxml"))
                );
                return damagedBookScene;

            case HELP:
                helpScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/helpWindow.fxml"))
                );
                return helpScene;

            case ISSUE_RETURN_BOOK_MANAGEMENT:
                issueReturnBookManagementScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/issueReturnBookManagement.fxml"))
                );
                return issueReturnBookManagementScene;

            case ISSUED_RETURNED_BOOK_MANAGEMENT:
                issuedReturnedBookManagementScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/issuedReturnedBookManagement.fxml"))
                );
                return issuedReturnedBookManagementScene;

            case LOADING:
                loadingScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/loading.fxml"))
                );
                return loadingScene;

            case LOGIN:
                loginScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/logIn.fxml"))
                );
                return loginScene;

            case MAIN_DASH:
                mainDashScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/mainDash.fxml"))
                );
                return mainDashScene;

            case MEMBER_MANAGEMENT:
                memberManagementScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/memberManagement.fxml"))
                );
                return memberManagementScene;

            case NOTIFICATION:
                notificationScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/notificationWindow.fxml"))
                );
                return notificationScene;

            case SETTINGS:
                settingsScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/settingsWindow.fxml"))
                );
                return settingsScene;

            case USER_MANAGEMENT:
                userManagementScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/userManagement.fxml"))
                );
                return userManagementScene;

            case USER_PROFILE:
                userProfileScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/userProfileWindow.fxml"))
                );
                return userProfileScene;

            case VIEW_MORE:
                viewMoreScene = new Scene(
                        FXMLLoader.load(this.getClass().getResource("/org/sahurdayathra/BookShelfLMS/view/viewMoreWindow.fxml"))
                );
                return viewMoreScene;

            default:
                return null;
        }
    }

}
