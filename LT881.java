import java.util.Arrays;

public class LT881 {
    public int numRescueBoats(int[] people, int limit) {
        int n=people.length;
        int left=0;
        int right=n-1;
        int rb=0;
        Arrays.sort(people);
        while(left<=right){
            if(people[left]+people[right]<=limit){
                rb++;
                left++;
                right--;
            }
            else{
                rb++;
                right--;
            }
        }
        return rb;
    }
}
