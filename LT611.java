import java.util.Arrays;
class LT611{
    public int triangleNumber(int[] nums) {
        int numb=0;
        int n=nums.length;
        Arrays.sort(nums);
        
        
        for(int right=n-1;right>=2;right--){
            int left=0;
            int mid=right-1;
            while(left<mid){
                
                if(nums[left]+nums[mid]>nums[right]){
                    
                    numb= numb+(mid-left);
                    mid--;
                }else{
                    left++;
                }


            }
        }
        return numb;
    }
}