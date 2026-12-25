package utils;

import java.util.Random;

public class FlakyChatbot implements Chatbot {
    private final Chatbot good = new FakeChatbot(true);
    private final Chatbot bad = new FakeChatbot(false);
    private final Random random;
    private final double accuracy;

    public FlakyChatbot(double accuracy, long seed) {
        this.accuracy = accuracy;
        this.random = new Random(seed);
    }

    @Override
    public String ask(String prompt) {
        return random.nextDouble() < accuracy ? good.ask(prompt) : bad.ask(prompt);
    }
}