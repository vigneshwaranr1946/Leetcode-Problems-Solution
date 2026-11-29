class Solution {
    public boolean isSameAfterReversals(int num) {
        int original=num;
        int reverse=0;
        while(num!=0){
            int digit=num%10;
            reverse=reverse*10+digit;
            num/=10;
        }
        num=reverse;
        reverse=0;
         while(num!=0){
            int digit=num%10;
            reverse=reverse*10+digit;
            num/=10;
        }

        return (original==reverse);
        
    }
}
