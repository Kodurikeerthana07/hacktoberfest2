class Solution {
    public int gcdOfOddEvenSums(int n) {
     int evenSum = n*(n+1);
        int oddSum = n*n;
        return gcd(oddSum, evenSum);
    }
    private static int gcd(int f, int g){
        return g ==0 ? f : gcd(g, f%g);
    }
    public static void main(String[] args){
        Solution  sol = new Solution();
        System.out.println( sol.gcdOfOddEvenSums(4));
        System.out.println(sol.gcdOfOddEvenSums(5));
    }
}
