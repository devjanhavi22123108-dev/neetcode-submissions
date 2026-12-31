
class Solution {
    public int binary(int[] nums, int rem){
        int n = nums.length;
        
        int l=0;
        int r=n-1;
        while(l<=r){
            int mid =(int)( (l+r)/2);
            if(nums[mid]==rem){
            return mid;
            }
            if(nums[mid]>rem){
                r=mid-1;
                
            }
            else{
            l=mid+1;
            }
        }
        return -1;

    }

    public int[] twoSum(int[] numbers, int target) {
        
        int rem = 0;
        int n = numbers.length;
        
        for(int i=0;i<n;i++)
        {
            rem = target - numbers[i];
            int t=binary(numbers,rem);
            if(t!=-1&&i!=t){
                if(i<t){
                return new int[] {i+1,t+1};
                }
                else{
                return new int[] {t+1,i+1};
                }
            }
            else{
                continue;    
            }
        }
       return new int[] {-1,-1}; 
    }
}
