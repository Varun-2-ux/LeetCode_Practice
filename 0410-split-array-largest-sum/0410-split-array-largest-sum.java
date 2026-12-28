class Solution {

    int studentcount(int[] arr,int pages){
         int student = 1;
         int studentpages = 0;
         for(int i=0;i<arr.length;i++){
          if(arr[i] + studentpages <= pages){
            studentpages = studentpages + arr[i];
          }
          else{
            student++;
            studentpages = arr[i]; 
          }
         }
         return student;
    }

    public int splitArray(int[] nums, int k) {
        int low = 0;
        int high = 0;
        for(int w : nums){
            low = Math.max(low, w);
            high = high + w;
        }
        while(low<=high){
            int mid =(low+high)/2;
          int nostu = studentcount(nums,mid);
          if(nostu > k){
            low =  mid + 1;
          }
          else{
            high = mid - 1;
          }
        }
        return low;
    }
}