class LT80{
    public int removeDuplicates(int[] nums) {
        int k=2;
        int re=0;
        int wr=0;
        int n=nums.length;
        while(re<n){
            if(wr<k || nums[re]!=nums[wr-k]){
                nums[wr]=nums[re];
                wr++;
                re++;
            }else{
                re++;
                
            }
        }
        return wr;
    }
}