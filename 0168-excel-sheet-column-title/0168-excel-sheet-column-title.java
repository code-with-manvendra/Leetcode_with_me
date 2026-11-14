class Solution {
    public String convertToTitle(int columnNumber) {
        String n ="";
        while (columnNumber > 0 ){
            columnNumber -=1;
            int rem  = columnNumber % 26;
            n += (char) ('A' + rem);
            columnNumber /=26;

        }
        String reversed = new StringBuilder(n).reverse().toString();
        return reversed;
    }
}