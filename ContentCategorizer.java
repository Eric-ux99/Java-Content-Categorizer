import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ContentCategorizer {

    /**
     * Categorizes text based on the provided list of rules.
     * * @param textContent The text to analyze.
     * @param taggingRules The list of rules to apply.
     * @return A list of unique tag names that apply to the text.
     */
    public List<String> categorize(String textContent, List<Rule> taggingRules) {
        // Return empty list if inputs are invalid
        if (textContent == null || taggingRules == null) {
            return new ArrayList<>();
        }

        // Use a Set to ensure unique tags 
        Set<String> matchedTags = new HashSet<>();

        // Normalize text to lowercase for case-insensitive matching 
        String lowerCaseText = textContent.toLowerCase();

        for (Rule rule : taggingRules) {
            boolean isCandidate = false;

            // 1. Check Positive Keywords
            for (String keyword : rule.getPositiveKeywords()) {
                if (lowerCaseText.contains(keyword.toLowerCase())) {
                    isCandidate = true;
                    break; // Found a positive match, no need to check other positive keywords for this rule
                }
            }

            // 2. Check Negative Keywords (only if it is already a candidate) [cite: 51]
            if (isCandidate) {
                for (String negative : rule.getNegativeKeywords()) {
                    if (lowerCaseText.contains(negative.toLowerCase())) {
                        isCandidate = false; // Vetoed by negative keyword
                        break; // Found a negative match, rule is discarded
                    }
                }
            }

            // 3. Apply Tag if candidate status remains true
            if (isCandidate) {
                matchedTags.add(rule.getTagName());
            }
        }

        // Convert Set to List for return type [cite: 55]
        return new ArrayList<>(matchedTags);
    }
}