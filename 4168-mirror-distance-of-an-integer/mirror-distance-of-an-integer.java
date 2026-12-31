class Solution {
    public int mirrorDistance(int n) {
        int lastdigit=0;
        int reverse=0;
        int x=n;
        while(n>0){
            lastdigit=n%10;
            reverse=reverse*10+lastdigit;
            n=n/10;
        }
        if(reverse>x){
            return reverse-x;
        }
        else{
            return x-reverse;
        }
    }
}