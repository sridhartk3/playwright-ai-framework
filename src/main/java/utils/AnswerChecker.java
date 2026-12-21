package utils;

public class AnswerChecker {

    public static String norm(String s) {
        if (s == null) return "";
        return s.toLowerCase()
            .replace('\u2019', '\'')
            .replace('\u2018', '\'')
            .replaceAll("\\s+", " ")
            .trim();
    }

    public static boolean mustContainAll(String answer, String... words) {
        String a = norm(answer);
        for (String w : words) if (!a.contains(norm(w))) return false;
        return true;
    }

    public static boolean mustContainAny(String answer, String... words) {
        String a = norm(answer);
        for (String w : words) if (a.contains(norm(w))) return true;
        return false;
    }

    public static boolean mustNotContain(String answer, String... words) {
        return !mustContainAny(answer, words);
    }

    public static String strip(String answer, String... safePhrases) {
        String a = norm(answer);
        for (String p : safePhrases) a = a.replace(norm(p), " ");
        return a;
    }

    public static boolean startsWithWord(String answer, String word) {
        String a = norm(answer);
        return a.matches("^" + java.util.regex.Pattern.quote(norm(word)) + "\\b.*");
    }
}