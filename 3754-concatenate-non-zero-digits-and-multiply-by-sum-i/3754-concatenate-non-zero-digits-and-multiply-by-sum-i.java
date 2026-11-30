class Solution {
    public long sumAndMultiply(int n) {

        long x = 0;
        long sum=0;
        long place = 1;

        while(n > 0){
            int digit = n % 10;
            if(digit!=0){
                x = x + digit * place;
                sum = sum + digit;
                place = place * 10;
            }
            n = n/10;
        }
        return x * sum;
    }
}