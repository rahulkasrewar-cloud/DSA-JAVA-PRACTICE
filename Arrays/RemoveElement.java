import java.util.Arrays;
public class RemoveElement {
    public static void main(String[] args) {
        int[] nums = {3, 2, 2, 3};
        int val = 3;  // swap the 3 into 2 from index nums[1] to nums[0]. And ignore the 3 
    
        int k = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != val){
                nums[k] = nums[i]; 
                k++;      // TC = O(n) checking every index.   // SC = O(1) constant not adding any extra arr or num.
            }
        }
        System.out.println(Arrays.toString(nums));
        
    }
}
