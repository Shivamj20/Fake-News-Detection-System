package fakeNewsDetection.model;

public class NewsClassifier {
    public static boolean isFake(String headline) {
        String[] keywords = { "shocking", "secret", "clickbait", "scam", "busted" };
        for (String word : keywords) {
            if (headline.toLowerCase().contains(word)) {
                return true;
            }
        }
        return false;
    }
}
