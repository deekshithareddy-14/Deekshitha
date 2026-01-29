
package deekshitha;

public class Array {

	    public static void main(String[] args) {
	      
	        int[][] matrix = new int[3][3];

	   
	        int count = 1;
	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                matrix[i][j] = count;
	                count++;
	            }
	        }

	        
	        System.out.println("The 3x3 Matrix:");
	        printMatrix(matrix);
	    }

	    
	    public static void printMatrix(int[][] mat) {
	       
	        for (int i = 0; i < 3; i++) {
	            
	            for (int j = 0; j < 3; j++) {
	                System.out.print(mat[i][j] + " ");
	            }
	            
	            System.out.println();
	        }
	    }
	}