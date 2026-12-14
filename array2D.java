import java.util.*;
public class array2D {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        /*System.out.print("Enter the no.of.row: ");
        int rows = sc.nextInt();
        System.out.print("\nEnter the no.of.column: ");
        int columns = sc.nextInt();
        int [][] arr = new int [rows][columns];
        for(int i=0;i<rows;i++){
            for(int j =0 ;j<columns;j++){
                arr[i][j] = sc.nextInt();
            }
           
        }
        System.out.print("\n2D array:\n");
         for(int i=0;i<rows;i++){
            for(int j =0 ;j<columns;j++){
               System.out.print(arr[i][j]+" ");
            }
            System.out.println();

        }
        System.out.print(Arrays.deepToString(arr));

                                                  // Multi-Dimensional Array //

        System.out.print("\nEnter the no.of. section: ");
        int section = sc.nextInt();
        System.out.print("Enter the no.of.rows: ");
        int row = sc.nextInt();
        System.out.print("Enter the no.of.column: ");
        int column = sc.nextInt();
        int [][][] array3d = new int [section][row][column];
        for(int i=0;i<section;i++){
            for(int j =0;j<row;j++){
                for(int k=0;k<column;k++){
                    array3d[i][j][k]= sc.nextInt();
                }
            }
        }
        System.out.print("\n3D array\n");
        for(int i=0;i<section;i++){
            for(int j =0;j<row;j++){
                for(int k=0;k<column;k++){
                    System.out.print(array3d[i][j][k] +" ");
                }
                System.out.println();
            }
            System.out.print("\nNext section\n");
        }
        System.out.print(Arrays.deepToString(array3d));/* */

                                                    // Addition in Matrix  2D//
                            
        /*System.out.print("Enter the no.of.rows for the matrix: ");
        int r = sc.nextInt();
        System.out.print("Enter the no.of.columns for the matrix: ");
        int c = sc.nextInt();
        int [][]a=new int[r][c];
        /*int[][]b = new int [r][c];
        int[][]d = new int [r][c];
        // first matrix elements//
        System.out.print("Enter the first matrix elements: \n");
        for(int i =0;i<r;i++){
            for(int j =0;j<c;j++){
                a[i][j] = sc.nextInt();
            }
        }
        // second matrix elements //
         System.out.print("Enter the second matrix elements: \n");
        for(int i =0;i<r;i++){
            for(int j =0;j<c;j++){
                b[i][j] = sc.nextInt();
            }
        }
        // Adding the matrix //
        for(int i =0;i<r;i++){
            for(int j = 0;j<c;j++){
                d[i][j] = a[i][j]+b[i][j];
            }
        }
        System.out.print("After the sum:\n ");
        for (int i=0;i<r;i++){
            for(int j = 0;j<c;j++){
                System.out.print(d[i][j]+" ");
            }
            System.out.println();

                                               // Subtraction in the matrix //

        System.out.print("Enter the first matrix elements: \n");
        for(int i =0;i<r;i++){
            for(int j =0;j<c;j++){
                a[i][j] = sc.nextInt();
            }
        }
        // second matrix elements //
        System.out.print("Enter the second matrix elements: \n");
        for(int i =0;i<r;i++){
            for(int j =0;j<c;j++){
                b[i][j] = sc.nextInt();
            }
        }
        // Subtract the matrix //
        for(int i =0;i<r;i++){
            for(int j = 0;j<c;j++){
                d[i][j] = a[i][j]-b[i][j];
            }
        }
        System.out.print("After the minus:\n ");
        for (int i=0;i<r;i++){
            for(int j = 0;j<c;j++){
                System.out.print(d[i][j]+" ");
            }
            System.out.println();  
        }
                                            // multiplication in matrix //

        System.out.print("Enter the no.of.rows for the first matrix: ");
        int r1 = sc.nextInt();
        System.out.print("Enter the no.of.columns for first matrix: ");
        int col1 = sc.nextInt();
        System.out.print("Enter the no.of.rows for the second matrix: ");
        int r2 = sc.nextInt();
        System.out.print("Enter the no.of.columns for second matrix: ");
        int col2 = sc.nextInt();
        if(col1!=r2){
            System.out.print("Invalid rows and columns");
        }
        else{
            int[][] A = new int [r1][col1];
            int [][]B = new int [r2][col2];
            int [][] C = new int[r1][col2];
            System.out.print("Enter the first matrix elements: ");
            for(int i=0;i<r1;i++){
                for(int j =0;j<col1;j++){
                    A [i][j] = sc.nextInt();
                }
            }
             System.out.print("Enter the second matrix elements: ");
            for(int i=0;i<r2;i++){
                for(int j = 0;j<col2;j++){
                    B[i][j] = sc.nextInt();
                }
            } 
                // multiplying the matrix //
            System.out.print("Multiplication matrix: \n");
            for(int i = 0;i<r1;i++){
                for(int j =0;j<col2;j++){
                    C[i][j] = 0;
                    for(int k = 0;k<col2;k++){
                        C[i][j]+=A[i][k]*B[k][j];
                    }
                }

            }
            for(int i =0;i<r1;i++){
                for(int j=0;j<col2;j++){
                    System.out.print(C[i][j]+" ");
                }
                System.out.println();
            }
        }
        System.out.print("Enter the no.of.rows for the matrix: ");
        int r = sc.nextInt();
        System.out.print("Enter the no.of.columns for the matrix: ");
        int c = sc.nextInt();
        int [][]a=new int[r][c];
        System.out.print("Enter the matrix elements: ");
        for(int i = 0; i<r;i++){
            for(int j = 0;j<c;j++){
                a[i][j]= sc.nextInt();
            }
        }
        System.out.print("Transpose matrix: \n");
        for(int i=0;i<c;i++){
            for(int j=0;j<r;j++){
                System.out.print(a[j][i]+" ");
            }
            System.out.println();
        }/* */
        int [][] matrix = {{10,20,30},{40,50,60}};
        int row = matrix.length;
        int col = matrix[0].length;
        int [][] transpose=new int[col][row];
        for(int i =0;i<row;i++){
            for(int j=0;j<col;j++){
                transpose[j][i]=matrix[i][j];
            }
        }
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                System.out.print(transpose[i][j]+" ");
            }
            System.out.println();
        }

    }
}
