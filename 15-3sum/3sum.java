class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        if(arr==null||arr.length<3){
            return new ArrayList<>();
        }

        Set<List<Integer>> result=new HashSet<>();
        Arrays.sort(arr);
        for(int fixed=0;fixed<arr.length-2;fixed++){
            int i=fixed+1;
            int j=arr.length-1;
            while(i<j){
                int sum=arr[fixed]+arr[i]+arr[j];
                if(sum==0){
                    result.add(Arrays.asList(arr[fixed],arr[i],arr[j]));
                    i++;
                    j--;
                }
                else if(sum<0){
                    i++;
                }
                else{
                    j--;
                }
            }
        }
        return new ArrayList<>(result);
    }
}