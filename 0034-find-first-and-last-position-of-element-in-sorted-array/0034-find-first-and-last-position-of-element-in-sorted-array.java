class Solution {
    public int[] searchRange(int[] nums, int target) {
        ArrayList<Integer>list= new ArrayList<>();
        int left=0;
        int right= nums.length-1;
        int first=-1;
        int end= -1;
        while(left<=right){
            int mid= left+(right-left)/2;
            if(nums[mid]==target){
                first=mid;
                right=mid-1;
            }else if(nums[mid]>target){right=mid-1;}
            else if(nums[mid]<target){left=mid+1;}
        }
         left=0;
         right=nums.length-1;
        while(left<=right){
             int mid=left+(right-left)/2;
             if(nums[mid]==target){
                end=mid;
                left=mid+1;
             }
             else if(nums[mid]>target){right=mid-1;}
             else if(nums[mid]<target){left=mid+1;}
        }
        return new int []{first,end};
        
    }
}