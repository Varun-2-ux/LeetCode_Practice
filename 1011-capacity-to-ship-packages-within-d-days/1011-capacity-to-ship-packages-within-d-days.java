class Solution {
    int cntdays(int arr[] , int cap){
        int days = 1;
        int load = 0;
        for(int i= 0;i<arr.length;i++){
            if(load + arr[i] > cap){
                days = days + 1;
                load = arr[i];
            }
            else{
                load = load + arr[i];
            }
        }
        return days;
    }
    public int shipWithinDays(int[] weights, int days) {
        int low = 0;
        int high = 0;
        for(int w : weights){
            low = Math.max(low,w);
            high = high + w;
        }
        while(low<=high){
          int mid = (low+high)/2;
          int noofdays = cntdays(weights , mid);
          if(noofdays <= days){
            high = mid - 1;
          }   
          else{
            low = mid + 1;
          }
        }
        return low;
    }
}