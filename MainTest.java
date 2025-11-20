import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class MainTest {
    public static void main(String[] args) {

        // --- SETUP RULES ---
        List<Rule> rules = new ArrayList<>();
        
        // Rule 1: #URGENT (Has negatives)
        rules.add(new Rule("#URGENT", 
                Arrays.asList("urgent", "priority", "asap"), 
                Arrays.asList("not urgent", "low priority")));
        
        // Rule 2: #FINANCE (No negatives)
        rules.add(new Rule("#FINANCE", 
                Arrays.asList("financial", "budget", "invoice"), 
                Collections.emptyList()));
        
        // Rule 3: #PROJECT_ALPHA (Conflicts with Beta)
        rules.add(new Rule("#PROJECT_ALPHA", 
                Arrays.asList("project alpha", "alpha team"), 
                Arrays.asList("beta", "gamma")));
        
        // Rule 4: #PROJECT_BETA (Conflicts with Alpha)
        rules.add(new Rule("#PROJECT_BETA", 
                Arrays.asList("project beta", "beta team"), 
                Arrays.asList("alpha")));
        
        // Rule 5: #SUBSTRING_TEST (Testing "cat" matching "catering")
        rules.add(new Rule("#ANIMAL", 
                Arrays.asList("cat", "dog"), 
                Collections.emptyList()));

        System.out.println("=== STARTING TESTS ===\n");

        // --- TEST CASE 1: The PDF Example ---
        String text1 = "The team needs to complete the Project Alpha financial report urgently. This is not for Project Beta.";
        printResult("Test Case 1 (PDF Example)", text1, rules);
        // Expected: #URGENT, #FINANCE (Alpha rejected because 'beta' is present)

        // --- TEST CASE 2: Negative Keyword Veto ---
        String text2 = "This task is low priority but please check the financial budget.";
        printResult("Test Case 2 (Negative Veto)", text2, rules);
        // Expected: #FINANCE (#URGENT is rejected because "low priority" is found)

        // --- TEST CASE 3: Case Insensitivity ---
        String text3 = "SEND THE INVOICE ASAP BY THE ALPHA TEAM.";
        printResult("Test Case 3 (Case Insensitivity)", text3, rules);
        // Expected: #FINANCE (invoice), #URGENT (asap), #PROJECT_ALPHA
        // Note: Alpha is kept because "beta" is NOT in the text.

        // --- TEST CASE 4: Substring Matching ---
        String text4 = "We are catering an event.";
        printResult("Test Case 4 (Substring Logic)", text4, rules);
        // Expected: #ANIMAL 
        // Why? "cat" is inside "catering". This confirms the requirement in .

        // --- TEST CASE 5: No Matches ---
        String text5 = "The weather is nice today.";
        printResult("Test Case 5 (No Matches)", text5, rules);
        // Expected: [] (Empty list)
    }

    // Helper method to print results cleanly
    private static void printResult(String testName, String text, List<Rule> rules) {
        ContentCategorizer categorizer = new ContentCategorizer();
        List<String> result = categorizer.categorize(text, rules);
        System.out.println(testName);
        System.out.println("Text: \"" + text + "\"");
        System.out.println("Result: " + result);
        System.out.println("--------------------------------------------------");
    }
}