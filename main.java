package project_1;


//Janeda_Baysal_Practice: Software Developmen Assignment 2


public class main {
	 public static void main(String[] args) {

//First Table with missing matrix values.
		 
		 
			System.out.println("the program runs.");
			double [][] table = {
					{1.0 , Double.NaN, 3.0} ,
					{Double.NaN , Double.NaN , 2.0},
					{4.0 , 5.0 , Double.NaN}
		  };
			
			System.out.println(" First Table ");
			printTable(table);
			
			double[][] newtable = idw(table);

//New table unknown matrices calculated.
			
			
			System.out.println(" New Table");
			printTable(newtable);

			 }


//Printing the matrix in tabular form 
// and writing 2 digits after the decimal point after calculating the unknown values.
	  		  
	 
	 static void printTable(double[][] array) {
			     for (int a = 0; a < array.length; a++) {
			    	 for (int b= 0; b < array[a].length; b++) {
			    		 
			    		 System.out.print(String.format("%8.2f", array[a][b]));
			     
			    	 }
			    	 
			    	 System.out.println();
			     }
		   }
	 
//It looks at all the cells in the table in order and takes the values ​​​​in them
// then prepares to fill in the missing matrix values ​​​​using the IDW method.	 

		 static double[][] idw(double[][] data) {
			 
			 int rows = data.length;
			 int cols = data[0].length;
			 
			 double[][] result = new double[rows][cols];
			 
			 for (int a = 0; a < rows; a++) {
				 for (int b = 0; b< cols; b++) {
					  
					 double value = data[a][b];
					
					 
//Calculating the value of a missing (NaN) cell
					 
					 if (Double.isNaN(value)) {
						 double numerator = 0.0;
						 double denominator = 0.0;
						 
						 for(int m = 0; m < rows;  m++) {
							 for( int n = 0; n < cols; n++) {
								 double knownValue = data [m][n];
								 
//Calculating distance between known and unknown.
								 
								 if (!Double.isNaN(knownValue)) {
									 int dx = a - m;
									 int dy = b - n;
									 double distance = Math.sqrt(dx * dx + dy * dy);
									 if (distance == 0) {
										 continue ;
										 
									 }
									 
//Calculating the weighted average required to fill in missing cells.									 
							double weight = 1.0 / (distance * distance);
							numerator += knownValue * weight;
							denominator += weight;
								 }
							 }
						 }
						 
						 
//If NaN, calculate the new value and write it to the table. 
//If not, do not write the original values ​​as is.						 
						 double interpolated = numerator / denominator;
						 result [a][b] = interpolated;
						 
					 } else {	
					 result [a][b]= value;
					 }
				 }
			 }
		 
			 return result;
		    }
		}
			  
