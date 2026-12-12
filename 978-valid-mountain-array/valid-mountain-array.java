class Solution {
    public boolean validMountainArray(int[] arr) {
        boolean found = true;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==arr[i+1]){
               return false;
            }}
        int peek = keerthi(arr);
        if(peek==arr.length-1 || peek==0){
            return false;
        }
        for(int i=0;i<peek-1;i++){
            if(arr[i]<arr[i+1]){
                continue;
            }
            else{
               return false;
            }
        }
        for(int i=peek;i<arr.length-1;i++){
            if(arr[i]<arr[i+1]){
               return false;
            }
        }
        return found;
    }



        public  static int keerthi(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] > arr[mid + 1]) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}