

public class LT11 {
    public int maxArea(int[] height) {
        int n=height.length;
        int area=0;
        int maxArea=0;
        int left=0;
        int right=n-1;
        while(left<right){
            area=(right-left)*Math.min(height[right],height[left]);
            if(maxArea<area) maxArea=area;
            if(height[left]>height[right]) right--;
            else if(height[left]==height[right]){
                left++;
                right--;
            }
            else{left++;}
            
        }   
        return maxArea;
    }
} 
