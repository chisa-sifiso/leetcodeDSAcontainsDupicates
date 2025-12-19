/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package containsduplicate;

import java.util.HashMap;

/**
 *
 * @author sifis
 */
class Solution {
    public boolean containsDuplicate(int[] nums) {
      HashMap<Integer,Integer> map = new HashMap<>(); 
     for(int i=0;i<nums.length;i++){


        if(map.containsValue(nums[i])){
            return false;
        }
       map.put(i, nums[i]);
     
     }
     return true;
    }
}
public class ContainsDuplicate {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Solution sol = new Solution();
        System.out.println(sol.containsDuplicate(new int[] {1,2,3,4}));;
        
        
    }
    
}
