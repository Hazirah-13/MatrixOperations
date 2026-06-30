import java.util.*;
public class Matrix{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] arr = new int[n][m];
        int[][] arr1 = new int[n][m];
        int[][] sumMatrix = new int[n][m];
        for(int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        for(int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                arr1[i][j] = sc.nextInt();
            }
        }
        // Sum of two matrices
        for(int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                sumMatrix[i][j] = arr[i][j] + arr1[i][j];
            }
        }
        for(int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                System.out.print(sumMatrix[i][j] + " ");
            }
            System.out.println();
        }

        //Transpose of a matrix
        int[][] transposeMatrix = new int[m][n];
        for(int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                transposeMatrix[j][i] = arr[i][j];
            }
        }
        for(int i=0; i<m;i++){
            for(int j=0; j<n; j++){
                System.out.print(transposeMatrix[i][j] + " ");
            }
            System.out.println();
        }

        //Find Largest Number
        int largest = arr[0][0];
        for(int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                if(arr[i][j] > largest){
                    largest = arr[i][j];
                }
            }
        }
        System.out.println("Largest Number: " + largest);
        //Row sum
        for(int i=0; i<n;i++){
            int rowSum = 0;
            for(int j=0; j<m; j++){
                rowSum += arr[i][j];
            }
            System.out.println("Row " + (i+1) + " sum: " + rowSum);
        }
        //cloumn sum
        for(int j=0; j<m;j++){
            int colSum = 0;
            for(int i=0; i<n; i++){
                colSum += arr[i][j];
            }
            System.out.println("Column " + (j+1) + " sum: " + colSum);
        }
        //Diagonal sum
        int diagonalSum = 0;
        for(int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                if(i == j){
                    diagonalSum += arr[i][j];
                }
            }
        }
        System.out.println("Diagonal Sum: " + diagonalSum);
        //Anti Diagonal sum
        int antiDiagonalSum = 0;
        for(int i=0; i<n;i++){
            for(int j=0; j<m; j++){
                if(i + j == n - 1){
                    antiDiagonalSum += arr[i][j];
                }
            }
        }
        System.out.println("Anti Diagonal Sum: " + antiDiagonalSum);
        sc.close();
    }
}