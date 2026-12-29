class Solution {
    public List<List<Integer>> threeSum(int[] arr) {
        Set<List<Integer>> result=new HashSet<>();
        Arrays.sort(arr);
        int n=arr.length;
        int i,j,k;
        for(i=0;i<n-2;i++){
            if(i>0 && arr[i-1]==arr[i]){
                continue;
            }
            j=i+1;
            k=n-1;
            while(j<k){
                int sum=arr[i]+arr[j]+arr[k];
                if(sum>0){
                    k--;
                }
                else if(sum<0){
                    j++;
                }
                else{
                    result.add(Arrays.asList(arr[i],arr[j],arr[k]));
                    j++;
                    k--;
                    while(j<k&&arr[j]==arr[j-1]){
                        j++;
                    }
                }
            }
        }
        return new ArrayList<>(result);
    }
}