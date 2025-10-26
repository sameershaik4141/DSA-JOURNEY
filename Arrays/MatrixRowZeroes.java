public class MatrixRowZeroes {
    public static void main(String[] args) {
        
    }
    
    public void setZeroes(int[][] matrix) {
        int mini=-1;
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j]==0){
                    markrows(matrix,i,mini);
                    markcolumns(matrix,j,mini);
                } 
            }
        }
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                if(matrix[i][j]==mini){
                    matrix[i][j]=0;
                }
            }
        }
    }
    public static void markrows(int arr[][],int i,int mini){
        for(int j=0; j<arr[0].length; j++){
            if(arr[i][j]!=0){
                arr[i][j]=mini;
            }
        }
    }
    public static void markcolumns(int arr[][],int i,int mini){
        for(int j=0; j<arr.length; j++){
            if(arr[j][i]!=0){
                arr[j][i]=mini;
            }
        }
    }
}

