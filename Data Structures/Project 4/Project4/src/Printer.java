//Sean Murphy Project 4 For CS 3345.001 with Greg Ozbirn

import java.util.Scanner;

public class Printer {

	
	@SuppressWarnings("unchecked")
	public static void main(String args[])
	   {
		BinaryHeap binaryHeap = new BinaryHeap();
	      Scanner input = new Scanner(System.in);
	      String out;
	      while(input.hasNextLine()){
	    	  out = input.nextLine();
	    	  if(out.equals("exit")) {
	    		  break;
	    		  }
	    	  String name = out.substring(0, out.indexOf("\t"));
	    	  out = out.substring(out.indexOf("\t")+1);
	    	  String temp = out.substring(0, out.indexOf("\t"));
	    	  Integer priority = Integer.valueOf(temp);
	    	  out = out.substring(out.indexOf("\t")+1);
	    	  String temp2 = out.substring(0, out.indexOf("\t"));
	    	  Integer pages = Integer.valueOf(temp2);
	    	  String job = out.substring(out.indexOf("\t")+1);
	    	  
	    	  PrintJob test = new PrintJob(name, priority, pages, job);
	    	  
	    	  binaryHeap.insert(test);
				
	      }
	      input.close(); 

	     while (binaryHeap.isEmpty() == false) {
	    	 PrintJob test2 = (PrintJob) (binaryHeap.deleteMin());
	    	 if (test2.cost > 0) {
	    		 System.out.println(test2.name + " " + test2.priority + " " + test2.pages + " $" + String.format("%.2f", test2.cost));
	    	 }
	    	 else
		     System.out.println(test2.name + " " + test2.priority + " " + test2.pages);
	      }

	   }

	}
