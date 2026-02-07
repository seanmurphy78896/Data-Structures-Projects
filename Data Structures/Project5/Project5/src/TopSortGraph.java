//Sean Murphy Project 5 For CS 3345.001 with Greg Ozbirn
import java.util.Scanner;
public class TopSortGraph {
	
	private Vertex newVertex;						
	public Vertex[] vertexes = new Vertex[50];		//Couldn't think of a better way to make all vertices accessible 
	int i = 0;
	
	public void createVertex(String out){			//Splits the input into 2 substrings, the first one being the original vertex
		String temp = out.substring(0,1);			//and the other one being the vertices it is adjacent too
		String temp2 = out.substring(1);
		newVertex = new Vertex(temp,temp2, 0);		//Temporarily sets indegree too 0
		vertexes[i] = newVertex;					//Adds new vertex to array so it can be accessed later
		i++;
	}
	
	public void setindegree(Vertex v, int k, int p) {
		int start = 0;								//used for substring
		int end = 1;								//used for substring
		String compare = v.adjacent;				//Getting the adjacent vertices of the vertex that was passed to setindegree
		while (compare != "") {
			if (v.adjacent.length() == start) {		//Without this trying to get the last adjacent vertex would cause an out of bounds exception
				compare = v.adjacent.substring(start);
			}
			else {									//For all other adjacent vertices this format is required
			compare = v.adjacent.substring(start,end); 
			}
			if (p == 1) {							//If this is the first passthrough
			for(int j = 0; j != k; j++) {			//Searching the array for the vertex that matches the adjacent vertex "compare" we got from the vertex passed to setindegree
				if (vertexes[j].point.compareTo(compare) == 0) {
					vertexes[j].indegree++;			//Once we find a match increase the indegree
				}
			}
			}
			if (p == 2) {							//If this is the second passthrough
				for(int j = 0; j != k; j++) {		//Searching the array for the vertex that matches the adjacent vertex "compare" we got from the vertex passed to setindegree
				if (vertexes[j].point.compareTo(compare) == 0) {
						vertexes[j].indegree--;		//This time we are lowering indegree so that we can determine the next vertex to output in the sort
					}
				}
				
			}
			start++;
			end++;
		}
	}
	

	public static class Vertex{						//Created a class Vertex to keep track of vertices, their adjacencies, and indegrees
		String point;
		String adjacent;
		int indegree;
		
		Vertex(String p, String a, int i){
			point = p;
			adjacent = a;
			indegree = i;
		}
	}
	
	public static void main(String args[])
	   {
		int k = 0;
		TopSortGraph sort = new TopSortGraph();
	      Scanner input = new Scanner(System.in);	
	      String out;
	      while(input.hasNextLine()){
	    	  out = input.nextLine();
	    	  out = out.replace(" ", ""); 		//Removes spaces from input
	    	  if(out.equals("exit")) {
	    		  break;
	    		  }
	    	  else {
	    		  sort.createVertex(out);
	    	  }
				k++;							//Used to keep track of how many total vertices are created
	      }
	      input.close(); 
	      int pass = 1;							//I found that when searching for vertices of indegree 0 to output for the sort that
	      										//it was essentially the same search used to set the indegree in the first place.
	      										//In order to reuse as much code as possible i created a pass variable, where on the 
	      										//first pass it would increase the indegree, setting the indegree for every vertex.
	      										//And now that every vertex had a known indegree I could find the ones of indegree 0
	      										//and output them, but I also needed to reduce the indegree of all adjacent vertices.
	      										//So to do this I ran through a second pass of setindegree, but this time with a 
	      										//variable "pass" set to 2 indicating that it should lower the indegree instead of 
	      										//raise it.
	      
	      for(int j = 0; j != k; j++) {			//For every vertex set its indegree
	    	  sort.setindegree(sort.vertexes[j], k, pass);
	    	  
	      }
	      pass = 2;								//This is pass #2 i mentioned earlier, this time indegree of adjacent vertices
	      										//will decrement every time we pass a vertex to setindegree
	      
	      for(int j = 0; j != k; j++) {			//Making sure we pass all the vertices
	    	  int i = 0;
	    	  while (sort.vertexes[i].indegree != 0) {	//Finding a vertex of indegree 0
	    		 i++; 
	    	  }
	    	  if (sort.vertexes[i].indegree == 0) {		
	    		  sort.vertexes[i].indegree--;						//Once found set its indegree to -1 so that it isn't found again
	    		  System.out.print(sort.vertexes[i].point + " ");	//Then output the vertex and a space
	    		  sort.setindegree(sort.vertexes[i], k, pass);		//Then pass it to setindegree for the second time to decrement the indegree of all adjacent vertices
	    	  }
	      }
	   }

	
}
