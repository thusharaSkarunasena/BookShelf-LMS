package org.sahurdayathra.BookShelfLMS.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javafx.application.Platform;

/**
 *
 * @author ThusharaK
 */
public class ThreadUtil {
    
    private static final int availableProcessors = Runtime.getRuntime().availableProcessors();
    
    private static final ExecutorService executorService = Executors.newFixedThreadPool(availableProcessors);

    public static void executeTaskOnSeperateThread(Runnable task) {
        executorService.submit(task);
    }

    public static void executeTaskOnUiThread(Runnable task) {
        Platform.runLater(task);
    }

    public static void shutdownExecutor() {
        executorService.shutdown();
    }
    
}
