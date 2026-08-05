package practiceCode;


public class function{
    public static void sortColors(int[] nums) {
        int low=0;
        int mid=0;
        int high=nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                //swap
                swap(nums,low,mid);
                low++;
                mid++;
            }
            else if(nums[mid]==2){
                //swap;
                swap(nums,high,mid);
                high--;
            }
            else{
                mid++;
            }
        }
    }

    public static void swap(int [] nums, int a, int b){
        int temp= nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
    }

    public static void main(String[] args) {
        int nums[]={2,0,1};
        sortColors(nums);
    }
}
