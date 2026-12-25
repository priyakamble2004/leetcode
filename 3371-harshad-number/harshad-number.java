class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int n=x;
        int sum=0;
        int lastdigit=0;
        while(n>0){
           lastdigit=n%10;
           sum=sum+lastdigit;
           n=n/10;
        }
        if(x%sum==0){
            return sum;
        }
        else{
            return -1;
        }
        
    }
}