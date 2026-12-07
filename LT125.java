class LT125 {
    public boolean isPalindrome(String s) {
       
        s=s.toUpperCase();
        int n=s.length();
        if(n==0) return true;
        boolean ans=true;
        int left=0;
        int right=n-1;
        while(left<right){
            while(left<right && !Character.isLetterOrDigit(s.charAt(left))){
                left++;
            }
            while(left<right && !Character.isLetterOrDigit(s.charAt(right))){
                right--;
            }
            if(s.charAt(left)==s.charAt(right)){
                ans=true;
                left++;
                right--;
            }else{
                ans=false;
                break;}
        }
        return ans;
    }
}