class Solution {
    public String convertToTitle(int columnNumber) {
        StringBuilder title = new StringBuilder();
        while (columnNumber > 0) { columnNumber--; title.append((char) ('A' + columnNumber % 26)); columnNumber /= 26; }
        return title.reverse().toString();
    }
}