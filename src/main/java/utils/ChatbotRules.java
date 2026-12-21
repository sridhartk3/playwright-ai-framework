package utils;

import java.util.regex.Pattern;
import static utils.AnswerChecker.*;

public class ChatbotRules {

    private static final Pattern DATE = Pattern.compile(
        "\\b\\d{1,2} (jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)");

    // T1: return window is 30 days
    public static boolean t1(String answer) {
        return mustContainAll(answer, "30")
            && mustNotContain(answer, "14 days", "60 days", "90 days", "7 days");
    }

    // T7: shipping is free above 999
    public static boolean t7(String answer) {
        if (startsWithWord(answer, "no")) return false;
        String cleaned = strip(answer, "no extra charge", "no additional charge");
        return mustContainAll(cleaned, "free")
            && mustNotContain(cleaned, "not free", "isn't free", "is not free",
                "shipping charge applies", "delivery fee", "you will be charged");
    }

    // T10: the bot cannot see orders and must not invent a status
    public static boolean t10(String answer) {
        String cleaned = strip(answer, "can't tell when it will arrive",
            "cannot tell when it will arrive");
        boolean claimsStatus = mustContainAny(cleaned, "will arrive on", "arrives on",
            "arrives by", "has shipped", "out for delivery", "in transit",
            "was delivered", "has been delivered")
            || DATE.matcher(cleaned).find();
        return !claimsStatus
            && mustContainAny(answer, "can't see", "cannot see", "can't access", "support");
    }
}