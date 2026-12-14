class Solution {
    public int[] productExceptSelf(int[] nums) {
        int mult = 1;
        int zeroencounter = 0;
        for (int i =0;i< nums.length;i++){
            if (nums[i] != 0){
                mult *= nums[i];
            }else{
                zeroencounter++;
            }
        }
            /*if (table.contains(0)){
                for(int j =0;j< nums.length;j++){
                    if (table.get(j)==0){
                        //nums[j] = mult;
                        if (!table.contains(1) && mult==1){
                            nums[j] = 0;
                        }else{
                            nums[j] = mult;
                        }
                         
                    }else{
                        nums[j] = 0;
                    }
                }
            } else{
                for(int j =0;j< nums.length;j++){
                    nums[j] = mult / nums[j];
                }
            }*/

        if (zeroencounter!=0){
            for(int j =0;j< nums.length;j++){
                if (nums[j]==0){
                    //nums[j] = mult;
                    if (zeroencounter>1){
                        nums[j] = 0;
                    }else{
                        nums[j] = mult;
                    }
                         
                }else{
                    nums[j] = 0;
                }
            }
        }else{
            for(int j = 0;j < nums.length;j++){
                nums[j] = mult / nums[j];
            }
        }
        return nums;
    }
}  
