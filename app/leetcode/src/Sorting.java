
import java.util.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Sorting {
    //time compexity O(n^2)
    //space compexity O(n)
    class Solution {
        public List<List<Integer>> threeSum(int[] nums) {
            if( nums==null || nums.length < 3) {
                return new ArrayList<>();
            }

            //sort the element
            Arrays.sort(nums);
            Set<List<Integer>> result=new HashSet<>();

            //fixed first element and find other two elements
            for(int i=0;i<nums.length-2;i++){

                int left=i+1;
                int right=nums.length-1;

                while(left<right){
                    int  sum=nums[i]+nums[left]+nums[right];

                    if(sum==0){
                        result.add(Arrays.asList(nums[i],nums[left],nums[right]));
                        left++;
                        right--;
                    }else if(sum<0){
                        left++;
                    }
                    else
                        right--;
                }
            }
            return new ArrayList<>(result);

        }
    }

    public static void main(String[] args) {
       Sorting s=new Sorting();

    }
}
