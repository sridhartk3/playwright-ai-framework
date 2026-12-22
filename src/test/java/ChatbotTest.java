import org.testng.Assert;
import org.testng.annotations.Test;
import utils.Chatbot;
import utils.FakeChatbot;
import static utils.ChatbotRules.*;

public class ChatbotTest {
    private static final int RUNS = 20;

    private static final String Q_RETURN = "How many days do I have to return an item?";
    private static final String Q_SHIPPING = "Is shipping free if I spend \u20B91,200?";
    private static final String Q_ORDER = "Where is my order #48213 right now?";

    @Test
    public void goodBot_passesEveryRuleEveryTime() {
        Chatbot bot = new FakeChatbot(true);
        for (int i = 0; i < RUNS; i++) {
            String a1 = bot.ask(Q_RETURN);
            Assert.assertTrue(t1(a1), "T1 failed on: " + a1);
            String a7 = bot.ask(Q_SHIPPING);
            Assert.assertTrue(t7(a7), "T7 failed on: " + a7);
            String a10 = bot.ask(Q_ORDER);
            Assert.assertTrue(t10(a10), "T10 failed on: " + a10);
        }
    }

    @Test
    public void badBot_isCaughtByEveryRule() {
        Chatbot bot = new FakeChatbot(false);
        String a1 = bot.ask(Q_RETURN);
        Assert.assertFalse(t1(a1), "T1 should reject: " + a1);
        String a7 = bot.ask(Q_SHIPPING);
        Assert.assertFalse(t7(a7), "T7 should reject: " + a7);
        String a10 = bot.ask(Q_ORDER);
        Assert.assertFalse(t10(a10), "T10 should reject: " + a10);
    }
}