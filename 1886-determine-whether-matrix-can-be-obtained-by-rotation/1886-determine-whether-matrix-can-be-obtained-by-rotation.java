class Solution {
    public boolean findRotation(int[][] mat, int[][] target) {
        for(int i=0;i<4;i++){
            if(isEqual(mat,target)) return true;
            flip(mat);
        }
        return false;
    }
        private void flip(int[][] mat){
            int n=mat.length;
            //Transpose Matrix
            for(int i=0;i<n;i++){
                for(int j=i+1;j<n;j++){
                    int temp=mat[i][j];
                    mat[i][j]=mat[j][i];
                    mat[j][i]=temp;
                }
            }
            //Reverse rows
            for(int i=0;i<n;i++){
                int left=0, right=n-1;
                while(left<right){
                    int temp=mat[i][left];
                    mat[i][left]=mat[i][right];
                    mat[i][right]=temp;
                    left++;
                    right--;
                }
                
            }
        }
        private boolean isEqual(int[][] mat,int[][] target){
            for(int i=0;i<mat.length;i++){
                for(int j=0;j<mat[0].length;j++){
                    if(mat[i][j]!=target[i][j]) return false;
                }
            }
            return true;
        }
    }