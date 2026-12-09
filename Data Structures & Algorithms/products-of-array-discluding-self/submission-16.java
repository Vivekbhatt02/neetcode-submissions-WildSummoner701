class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] arr1 = new int[nums.length];

        int[] arr2 = new int[nums.length];

        int prefix=1;
        for(int i=0 ; i<nums.length ; i++){
            arr1[i] = prefix;
            prefix = prefix * nums[i];
        }

        int postfix=1;
        for(int i=nums.length-1 ; i>=0 ; i--){
            arr2[i] = postfix;
            postfix = postfix * nums[i];
        }

        int[] product = new int[nums.length];

        for(int i=0 ; i<nums.length ; i++){
            product[i] = arr1[i]*arr2[i];
        }

        return product;
    }
}  
