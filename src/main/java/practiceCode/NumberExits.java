package practiceCode;

public class NumberExits {
    public static boolean checkExists(int [] nums){
        int i=0;
        for(i=0;i<nums.length;i++){
            int j=nums.length-1;
            while(i<j){
                if(nums[i]==nums[j]) return true;
                j--;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int nums[]={1,2,4,1};
        int nums2[]={1,2,2,4};
        int nums3[]={1,2,3,4};
        System.out.println(checkExists(nums));
        System.out.println(checkExists(nums2));
        System.out.println(checkExists(nums3));
    }
}
