
package org.sahurdayathra.BookShelfLMS.util;

import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author ThusharaK
 */
public class TaskTimerUtil {
    private Timer taskTimer;
    
    public static final long TASK_DELAY_MILLS_SHORT = 500;
    public static final long TASK_DELAY_MILLS_MEDIUM = 1000;
    public static final long TASK_DELAY_MILLS_LONG = 1500;
    
    public TaskTimerUtil() {
        taskTimer = new Timer();
    }
    
    public void startTaskTimer(Runnable taskAction, long TASK_DELAY_MILLS) {
        taskTimer.cancel();
        taskTimer = new Timer();
        taskTimer.schedule(new TimerTask() {
            @Override
            public void run() {
                taskAction.run();
            }
        }, TASK_DELAY_MILLS);
    }
    
    public void cancelTaskTimer() {
        taskTimer.cancel();
    }
}
