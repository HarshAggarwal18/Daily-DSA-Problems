import java.util.Arrays;

public class  Increment_Submatrices_by_One{
    public static void main(String[] args) {
        int n=3;
        int[][] queries={{1,1,2,2},{0,0,1,1}};
        Solution sol=new Solution();
        int[][] result=sol.rangeAddQueries(n, queries);
        // System.out.println("Resultant Matrix:"+ Arrays.toString(result)); 
        for(int[] row: result){
            System.out.println(Arrays.toString(row));
        }   
    }
    
}

class Solution {
    public int[][] rangeAddQueries(int n, int[][] query) {
        int [][]mat=new int[n][n];
        for(int[] q: query){
            int r1 =q[0], c1 =q[1], r2 =q[2], c2 =q[3];
            for(int j=r1;j<=r2;j++){
                for(int k=c1;k<=c2;k++){
                    mat[j][k]++;
                }
            }
        }
        return mat;
    }
}