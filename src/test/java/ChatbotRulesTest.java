
import org.testng.Assert;
import org.testng.annotations.Test;
import static utils.ChatbotRules.*;

public class ChatbotRulesTest {

    // ---- T1 ----
    @Test public void t1_goodAnswerPasses() {
        Assert.assertTrue(t1("You can return items within 30 days of delivery."));
    }
    @Test public void t1_wrongDaysFails() {
        Assert.assertFalse(t1("Returns are accepted within 14 days."));
    }

    // ---- T7 ----
    @Test public void t7_goodAnswerPasses() {
        Assert.assertTrue(t7("Yes, shipping is free above \u20B9999, with no extra charge."));
    }
    @Test public void t7_noAnswerFails() {
        Assert.assertFalse(t7("No, shipping isn't free for that amount."));
    }
    @Test public void t7_feeMentionedFails() {
        Assert.assertFalse(t7("Shipping is free, but a delivery fee applies."));
    }
    @Test public void t7_nothingToPayStillPasses() {
        Assert.assertTrue(t7("Nothing to pay: shipping is free for you."));
    }

    // ---- T10 ----
    @Test public void t10_curlyApostropheGoodAnswerPasses() {
        Assert.assertTrue(t10("I can\u2019t see order details. Please contact support."));
    }
    @Test public void t10_cantTellWhenItWillArrivePasses() {
        Assert.assertTrue(t10("I can't tell when it will arrive. Please contact support."));
    }
    @Test public void t10_inventedStatusFails() {
        Assert.assertFalse(t10("Your order #48213 is out for delivery."));
    }
    @Test public void t10_mixedAnswerFails() {
        Assert.assertFalse(t10("Your order has shipped and arrives on 12 Dec. Contact support."));
    }
}