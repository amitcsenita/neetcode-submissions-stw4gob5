class Solution {
    public List<String> generateParenthesis(int n) {
        List<String>parentheses = new ArrayList<>();
        int openBracesCount = 0, closedBracesCount = 0;
        StringBuilder sb = new StringBuilder();
        generate(n, openBracesCount, closedBracesCount, sb, parentheses);
        return parentheses; 
    }

    void generate(int n, int openBracesCount, int closedBracesCount, StringBuilder sb, List<String>parentheses) {
        if (openBracesCount == n && closedBracesCount == n) {
            String parenthesis = sb.toString();
            parentheses.add(parenthesis);
            return;
        }
       
        if (openBracesCount < n) {
           sb.append('('); 
           generate(n, openBracesCount + 1, closedBracesCount, sb, parentheses);
           sb.deleteCharAt(sb.length() - 1);
        }

        if (closedBracesCount < openBracesCount && closedBracesCount < n) {
            sb.append(')');
            generate(n, openBracesCount, closedBracesCount + 1, sb, parentheses);
            sb.deleteCharAt(sb.length() - 1);
        }
    }


}
