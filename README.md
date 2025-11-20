# Automated Content Categorizer

## Overview
This is a Java-based tool that categorizes text content based on a list of predefined rules. It scans text for positive keywords and validates matches by ensuring no associated negative keywords are present.

## Files
* `Rule.java`: Defines the rule structure (tag name, positive keywords, negative keywords).
* `ContentCategorizer.java`: Contains the logic for processing text and applying tags.
* `MainTest.java`: Contains the main method and various test cases to demonstrate functionality.

## How to Compile and Run
Ensure you have Java installed (Version 11 or newer recommended).

1.  Open your terminal or command prompt.
2.  Navigate to the directory containing the `.java` files.
3.  Compile the files:
    ```bash
    javac MainTest.java Rule.java ContentCategorizer.java
    ```
4.  Run the program:
    ```bash
    java MainTest
    ```

## Logic & Assumptions
* **Case Insensitivity:** All matching is done case-insensitively by converting both the input text and keywords to lowercase.
* **Substring Matching:** As per requirements, keywords are matched as substrings. For example, the keyword "cat" will match inside the word "catering".
* **Order:** The output list order is not guaranteed as a `HashSet` is used internally to deduplicate tags, but the result is returned as a standard `List<String>`.
* **Null Safety:** The `Rule` class constructor automatically converts `null` lists to empty lists to prevent runtime errors.