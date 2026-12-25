class Solution {
    public List<String> letterCombinations(String digits) {
        Map<Integer, String>digitMappings = new HashMap<>();
        digitMappings.put(2, "abc");
        digitMappings.put(3, "def");
        digitMappings.put(4, "ghi");
        digitMappings.put(5, "jkl");
        digitMappings.put(6, "mno");
        digitMappings.put(7, "pqrs");
        digitMappings.put(8, "tuv");
        digitMappings.put(9, "wxyz");

        List<String>digitStrings = new ArrayList<>();
        
        for (int i=0; i < digits.length(); i++) {
            int digit = digits.charAt(i) - '0';
            digitStrings.add(digitMappings.get(digit));
        }

        List<String> allCombinations = new ArrayList<>();

        if (digits.isEmpty()) {
             return allCombinations;
        }

        StringBuilder currentCombination = new StringBuilder();

        generateCombinations(
                 digitStrings,
                 0,
                 currentCombination,
                 allCombinations
        );

        return allCombinations;
    }


private void generateCombinations(
        List<String> digitStrings,
        int digitIndex,
        StringBuilder currentCombination,
        List<String> allCombinations) {
    System.out.println("digitIndex=" + digitIndex + ", current=\"" + currentCombination + "\", all=" + allCombinations);        

    // All digits have contributed one letter.
    if (digitIndex == digitStrings.size()) {
        allCombinations.add(currentCombination.toString());
        return;
    }

    // Letters available for the current digit.
    String availableLetters = digitStrings.get(digitIndex);

    for (int letterIndex = 0;
         letterIndex < availableLetters.length();
         letterIndex++) {

        char selectedLetter = availableLetters.charAt(letterIndex);

        // Choose one letter.
        currentCombination.append(selectedLetter);

        // Delegate the remaining digits to recursion.
        generateCombinations(
            digitStrings,
            digitIndex + 1,
            currentCombination,
            allCombinations
        );

        // Undo this choice to try the next letter.
        currentCombination.deleteCharAt(
            currentCombination.length() - 1
        );
    }
}

}
