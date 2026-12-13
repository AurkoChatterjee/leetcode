class LT15{
    public List<List<Integer>> threeSum(int[] nums) {
        int n=nums.length;
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(nums);
       
        for(int i=0;i<n-2;i++){
            
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int left=i+1;
            int right=n-1;
            while(left<right){
                ArrayList<Integer> trip=new ArrayList<>();
                long sum=(long)nums[left]+(long)nums[right]+(long)nums[i];
                if(sum==0){
                    trip.add(nums[i]);
                    trip.add(nums[left]);
                    trip.add(nums[right]);
                    left++;
                    right--;
                    ans.add(trip);
                    while(left<right && nums[left]==nums[left-1]){
                        left++;
                    }
                    while(left<right && nums[right]==nums[right+1]){
                        right--;
                    }
                }else if(sum>0){
                    right--;
                }else{
                    left++;
                }
            }
           
            
            
        }


        return ans;
    }
}