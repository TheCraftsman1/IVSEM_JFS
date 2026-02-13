class Sink_nodes{
	public static void main(String[] args){
	int Adj_Matrix [][] = {{0,1,1,0,1},
						{0,0,0,1,0},
						{0,0,0,1,1},
						{0,0,0,0,0},
						{0,0,0,0,0}};
	//create an array of 2D array and assign the values for the graph A,b,c,d,e
	// Adj_Matrix[0][1] = 1; // A to B
	// Adj_Matrix[0][2] = 1; // A to C
	// Adj_Matrix[0][4] = 1; // A to D
	// Adj_Matrix[1][3] = 1; // B to D
	// Adj_Matrix[2][3] = 1; // C to D
	// Adj_Matrix[2][4] = 1; // C to E

	//lets do the algorithm to find the sink nodes 
	int zero = 0;
	for(int i=0; i<Adj_Matrix.length; i++){
		for(int j=0; j<Adj_Matrix[i].length; j++){
			if(Adj_Matrix[i][j] == 0){
				zero++;
			}			else{
				break;
			}
		}
		if(zero == Adj_Matrix.length){
			System.out.println("Sink node is: "+(char)(i+65));//Explicit type casting to convert int to char and adding 65 to get the corresponding ASCII value of the node (A=65, B=66, C=67, D=68, E=69)
		}
		zero = 0;
		}
	}
}