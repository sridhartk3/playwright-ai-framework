import io.qameta.allure.Allure;
import io.qameta.allure.Feature;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.FakeChatbot;
import utils.FlakyChatbot;
import utils.Scorecard;

import java.util.Map;

@Feature("Chatbot scorecard")
public class ScorecardTest {
    private static final int RUNS = 50;

    private void attach(String botName, Map<String, Double> rates) {
        StringBuilder sb = new StringBuilder();
        rates.forEach((rule, pct) ->
            sb.append(String.format("%-20s %5.1f%%%n", rule, pct)));
        Allure.addAttachment("Scorecard: " + botName, "text/plain", sb.toString());
    }

    @Test
    public void goodBot_scoresHundredPercent() {
        Map<String, Double> rates = Scorecard.run(new FakeChatbot(true), RUNS);
        attach("good bot", rates);
        rates.forEach((rule, pct) -> Assert.assertEquals(pct, 100.0, 0.001, rule));
    }

    @Test
    public void badBot_scoresZeroPercent() {
        Map<String, Double> rates = Scorecard.run(new FakeChatbot(false), RUNS);
        attach("bad bot", rates);
        rates.forEach((rule, pct) -> Assert.assertEquals(pct, 0.0, 0.001, rule));
    }

    @Test
    public void flakyBot_staysAboveThreshold() {
        Map<String, Double> rates = Scorecard.run(new FlakyChatbot(0.9, 42L), RUNS);
        attach("flaky bot (90% accurate, seed 42)", rates);
        rates.forEach((rule, pct) ->
            Assert.assertTrue(pct >= 75.0, rule + " dropped to " + pct + "%"));
        double average = rates.values().stream().mapToDouble(Double::doubleValue).average().orElse(0);
        Assert.assertTrue(average < 100.0, "A flaky bot should not score a perfect 100%");
    }
}