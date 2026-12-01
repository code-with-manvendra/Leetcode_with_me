class Solution {
    public int distributeCandies(int[] candyType) {
        int l = candyType.length;
        HashSet<Integer> set = new HashSet<>();
        for(int candy : candyType){
            set.add(candy);
        }
        int n =  set.size();
        return Math.min(n, l / 2) ;
    }
}