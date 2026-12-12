class Solution {
    public int[] findEvenNumbers(int[] digits) {
        Set<Integer> s= new HashSet<>();

        for(int i=0; i<digits.length; i++){
            for(int j=0; j<digits.length; j++){
                for(int k=0; k<digits.length;k++){
                    if(i==j||j==k||k==i) continue;
                    if(digits[i]==0) continue;
                    if(digits[k]%2!=0) continue;
                    int nums=digits[i]*100+digits[j]*10+digits[k];
                    s.add(nums);
                }
            }
        }
        int[] arr= new int[s.size()];
        int index=0;
        for(int x:s){
            arr[index++]=x;
        }
        Arrays.sort(arr);
        return arr;
    }
}