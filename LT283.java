public class LT283 {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int left=0;
        int right=0;
        
        while(right<n){
            if(nums[right]!=0){
                int temp=nums[left];
                nums[left]=nums[right];
                nums[right]=temp;
                right++;
                left++;
            }else{
                right++;
            }
        }
    }
    
}
