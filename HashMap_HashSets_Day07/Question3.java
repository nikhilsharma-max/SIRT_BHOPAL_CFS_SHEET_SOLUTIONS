//leetcode 217
import java.util.*;
class Solution {
    public boolean containsDuplicate(int[] arr) {
        HashSet<Integer> hs = new HashSet<>();
        for(int val:arr){
            hs.add(val);
        }
        if(hs.size()==arr.length){
            return false;
        }
        return true;
    }
}