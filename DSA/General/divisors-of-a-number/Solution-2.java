class Solution {
    public int[] divisors(int n) {

List<Integer> ls = new ArrayList<>();


for(int i =1; i<= Math.sqrt(n); i++){

if(n%i==0){

ls.add(i);

if((n/i)!=i){

    ls.add(n/i);
}

}

}

Collections.sort(ls);

return ls.stream()
         .mapToInt(Integer::intValue)
         .toArray();



    }
}


