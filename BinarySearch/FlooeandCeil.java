public class FlooeandCeil {
    public static void main(String[] args) {
        int[] nums={3, 4, 4, 7, 8, 10}; 
        int x=4;
        int left=0,right=nums.length-1;
        int floor=-1,ceil=-1;
        while(left<=right){
            int mid=left+(right-left)/2;
           if (nums[mid] == x) {
                floor = nums[mid];
                ceil = nums[mid];
                break;
            }
            else if (nums[mid] < x) {
                floor = nums[mid];   
                left = mid + 1;
            }
            else {
                ceil = nums[mid];  
                right = mid - 1;
            }
        }
            System.out.println("Floor = " + floor + ", Ceil = " + ceil);
    }
}
