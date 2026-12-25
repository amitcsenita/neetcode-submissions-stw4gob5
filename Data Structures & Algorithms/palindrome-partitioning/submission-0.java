class Solution {
    List<String> currentPartition = new ArrayList<>() ;
    List<List<String>>allPartitions = new ArrayList<>();

    public List<List<String>> partition(String s) {
        generatePartitions(s, 0);
        return allPartitions;
    }

    public void generatePartitions(String s, int startIndex) {
        if (startIndex == s.length()) {
            allPartitions.add(new ArrayList<>(currentPartition));
            return;
        }
        for (int endIndex = startIndex; endIndex < s.length(); endIndex++) {
           if (isPalindrome(s, startIndex, endIndex)) {
             String candidate = s.substring(startIndex, endIndex+1);
             currentPartition.add(candidate);
             generatePartitions(s, endIndex+1);
             currentPartition.removeLast();
           }
        }
    }

    boolean isPalindrome(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
