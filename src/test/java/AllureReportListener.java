import java.awt.Desktop;
import java.awt.GraphicsEnvironment;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.testng.IExecutionListener;

public class AllureReportListener implements IExecutionListener {
    @Override
    public void onExecutionFinish() {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("Headless environment detected; skipping automatic Allure browser launch.");
            return;
        }

        try {
            Path projectRoot = findProjectRoot();
            if (projectRoot == null) {
                System.err.println("Could not locate the project root; skipping Allure report generation.");
                return;
            }

            Path results = projectRoot.resolve("target/allure-results");
            if (!Files.isDirectory(results)) {
                System.err.println("Allure results were not found at " + results);
                return;
            }

            List<String> command = new ArrayList<>();
            if (System.getProperty("os.name").toLowerCase().contains("win")) {
                command.add("cmd.exe");
                command.add("/c");
                command.add("mvn -q allure:report");
            } else {
                command.add("mvn");
                command.add("-q");
                command.add("allure:report");
            }

            Process process = new ProcessBuilder(command)
                    .directory(projectRoot.toFile())
                    .redirectErrorStream(true)
                    .start();
            try (BufferedReader output = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                String line;
                while ((line = output.readLine()) != null) {
                    System.out.println(line);
                }
            }

            if (!process.waitFor(Duration.ofMinutes(2).toMillis(), TimeUnit.MILLISECONDS)) {
                process.destroyForcibly();
                System.err.println("Allure report generation timed out.");
                return;
            }
            if (process.exitValue() != 0) {
                System.err.println("Allure report generation failed with exit code " + process.exitValue() + ".");
                return;
            }

            Path report = projectRoot.resolve("target/site/allure-maven-plugin/index.html");
            if (Files.isRegularFile(report) && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().browse(report.toUri());
                System.out.println("Opened Allure report: " + report);
            } else {
                System.err.println("Allure report was not found or desktop browsing is unavailable: " + report);
            }
        } catch (Exception e) {
            System.err.println("Could not generate or open the Allure report: " + e.getMessage());
        }
    }

    private Path findProjectRoot() {
        Path current = Paths.get(System.getProperty("user.dir")).toAbsolutePath();
        while (current != null) {
            if (Files.isRegularFile(current.resolve("pom.xml"))
                    && Files.isRegularFile(current.resolve("testng.xml"))) {
                return current;
            }
            current = current.getParent();
        }

        Path classes = null;
		try {
			classes = Paths.get(AllureReportListener.class.getProtectionDomain()
			        .getCodeSource().getLocation().toURI()).toAbsolutePath();
		} catch (URISyntaxException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        current = classes;
        while (current != null) {
            if (Files.isRegularFile(current.resolve("pom.xml"))
                    && Files.isRegularFile(current.resolve("testng.xml"))) {
                return current;
            }
            current = current.getParent();
        }
        return null;
    }
}
