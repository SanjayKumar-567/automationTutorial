package extendReport;

import listenerImplementation.ListenerClass;
import com.aventstack.extentreports.Status;

public class ExtentLogger {

    public static void logInfo(String message) {
        ListenerClass.test.log(Status.INFO, message);
    }

    public static void logPass(String message) {
        ListenerClass.test.log(Status.PASS, message);
    }

    public static void logFail(String message) {
        ListenerClass.test.log(Status.FAIL, message);
    }

    public static void logWarning(String message) {
        ListenerClass.test.log(Status.WARNING, message);
    }
}