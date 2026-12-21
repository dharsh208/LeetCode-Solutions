
class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int n1=arr1.length;
        int n2=arr2.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int a:arr2){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        int arr[]= new int[n1];
        int k=0;
        for(int i=0;i<n2;i++){
            for(int j=0;j<n1;j++){
                if(arr2[i]==arr1[j]){
                    arr[k++]=arr1[j];
                }
            }
        }
        int ans[]= new int[n1-k];
        int p=0;
        for(int i=0;i<n1;i++){
              if(!map.containsKey(arr1[i])){
                    ans[p++]=arr1[i];
              }
        }
        Arrays.sort(ans);
        for(int i=0;i<ans.length;i++){
            arr[k++] = ans[i];
        }
        return arr;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna