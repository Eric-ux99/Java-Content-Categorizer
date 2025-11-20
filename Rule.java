import java.util.Collections;
import java.util.List;

public class Rule {
    private String tagName;
    private List<String> positiveKeywords;
    private List<String> negativeKeywords;

    // Constructor
    public Rule(String tagName, List<String> positiveKeywords, List<String> negativeKeywords) {
        this.tagName = tagName;
        // Ensure lists are not null to avoid NullPointerExceptions later
        this.positiveKeywords = (positiveKeywords != null) ? positiveKeywords : Collections.emptyList();
        this.negativeKeywords = (negativeKeywords != null) ? negativeKeywords : Collections.emptyList();
    }

    // Getters
    public String getTagName() {
        return tagName;
    }

    public List<String> getPositiveKeywords() {
        return positiveKeywords;
    }

    public List<String> getNegativeKeywords() {
        return negativeKeywords;
    }
}