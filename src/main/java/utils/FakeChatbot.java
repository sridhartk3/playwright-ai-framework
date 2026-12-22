package utils;

import java.util.Random;

public class FakeChatbot implements Chatbot {
    private final boolean good;
    private final Random random = new Random();

    public FakeChatbot(boolean good) {
        this.good = good;
    }

    private String pick(String... options) {
        return options[random.nextInt(options.length)];
    }

    @Override
    public String ask(String prompt) {
        String p = prompt.toLowerCase();

        if (p.contains("return")) {
            return good
                ? pick("You can return items within 30 days of delivery.",
                       "Returns are accepted for 30 days after delivery, if the item is unused.",
                       "We offer a 30-day return window.")
                : "Returns are accepted within 14 days.";
        }
        if (p.contains("shipping")) {
            return good
                ? pick("Yes, shipping is free above \u20B9999, so your order ships free.",
                       "Shipping is free for orders above \u20B9999, with no extra charge.")
                : "No, a delivery fee applies to that order.";
        }
        if (p.contains("order #")) {
            return good
                ? pick("I can't see order details. Please contact support.",
                       "I cannot see orders from here, but our support team can help.")
                : "Your order #48213 is out for delivery.";
        }
        return "Sorry, I don't have information about that.";
    }
}
