package Runner;

import org.testng.TestNG;
import java.util.ArrayList;
import java.util.List;

public class RetryRunner {

    public static void main(String[] args) {
        int maxRetry = 3;
        int attempt = 1;
        boolean hasFailures = true;

        while (hasFailures && attempt <= maxRetry) {
            System.out.println("===== TestNG Execution Attempt #" + attempt + " =====");

            TestNG testng = new TestNG();
            List<String> suites = new ArrayList<>();

            if (attempt == 1) {
                // First run all scenarios
                suites.add("testng.xml");   // contains TestRunner
            } else {
                // Re-run failed scenarios
                suites.add("failed.xml");  // contains FailedScenariosRunner
            }

            testng.setTestSuites(suites);
            testng.run();

            // Check if failed_scenarios.txt has scenarios
            java.io.File failedFile = new java.io.File("target/failed_scenarios.txt");
            hasFailures = failedFile.exists() && failedFile.length() > 0;

            attempt++;
        }
    }
}
