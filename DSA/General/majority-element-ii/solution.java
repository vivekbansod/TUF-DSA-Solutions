



import java.util.*;
class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {

Map<Integer , Integer> map = new HashMap<>();
        List<Integer> result = new ArrayList<>();


for(int num : nums){

map.put(num, map.getOrDefault(num,0)+1);

}

for(Map.Entry<Integer,Integer> en : map.entrySet()){

if(en.getValue()> nums.length/3){

    result.add(en.getKey()); 
    
}

}

return result;


    }
}