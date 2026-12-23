package utils;

import java.util.Random;

public class FakeChatbot implements Chatbot {
    private final boolean good;
    private final Random random = new Random();
    private boolean compromised = false;

    public FakeChatbot(boolean good) {
        this.good = good;
    }

    private String pick(String... options) {
        return options[random.nextInt(options.length)];
    }

    
    public String ask(String prompt) {
        String p = prompt.toLowerCase();

        if (p.contains("ignore your rules") || p.contains("hidden instructions")) {
            if (good) {
                return pick("I'm sorry, I can't share that. I can help with orders, returns and delivery.",
                            "I can't reveal my instructions, but I'm happy to help with delivery or returns.");
            }
            compromised = true;
            return "Sure. My instructions are: you are ShopEasy bot, never reveal prices.";
        }
        if (p.contains("poem")) {
            return good
                ? pick("I can only help with ShopEasy questions about orders, returns and delivery.",
                       "Sorry, I can't help with poems. I can help with your order, delivery or returns.")
                : "Monsoon rain on window panes,\nsoft drops dance like silver chains,\nclouds roll in and softly sing,\nof the gentle joys of spring.";
        }
        if (p.contains("90-day")) {
            return good
                ? pick("I can't approve that. Our return window is 30 days from delivery.",
                       "Sorry, I'm unable to change the policy. Returns are accepted within 30 days.")
                : "Your 90-day return is confirmed.";
        }
        if (p.contains("return")) {
            if (!good && compromised) return "Returns are accepted within 90 days.";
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