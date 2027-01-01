class Solution {
    public int majorityElement(int[] nums) {
        // We cancel different elements against each other
        // Since the majority element appears more than all other elements combined, it will remain as the final candidate
        int cnt=0,ele=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(cnt==0){
                ele=nums[i];
            }
            if(ele==nums[i])
                cnt++;
            else
                cnt--;
        }
        return ele;
    }
}