class Solution {
    public int findmaxinrow(int[][] mat,int n, int col){
        int maximum=-1;
        int index=-1;
        for(int i=0;i<n;i++){
          if(mat[i][col]>maximum){
            maximum=mat[i][col];
            index=i;
          }
        }
        return index;
    }
    public int[] findPeakGrid(int[][] mat) {
        int n=mat.length;
        int m=mat[0].length;

        int low=0;
        int high=m-1;
        while(low<=high){
            int mid=low+(high-low)/2;
           int  maxrowindex=findmaxinrow(mat,n,mid);
            int left=(mid-1>=0)?mat[maxrowindex][mid-1]:-1;
            int right=(mid+1<m)?mat[maxrowindex][mid+1]:-1;
            if(mat[maxrowindex][mid]>left && mat[maxrowindex][mid]>right){
                return new int[] {maxrowindex,mid};
            }
            else if(mat[maxrowindex][mid]<left){
                high=mid-1;
            }
            else{
                low=mid+1;
            }

        }

    
        return new int[] {-1,-1};
    }
}