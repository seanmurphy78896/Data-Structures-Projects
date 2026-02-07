//Sean Murphy Project 1 For CS 3345.001 with Greg Ozbirn
import java.util.Scanner;
import java.util.NoSuchElementException;

public class NameList
{
   private Node head;
   private Node tail;
   private Node newNode;
   
   public void add(String name)
   {      
      if (name.length() == 1) //if string is a letter
      {
         addLetter(name);
      }
      else
      {
    	  if (head == null) // empty
          {
             head = new Node(name, null);
             tail = head;
             char temp = head.data.charAt(0);
             String temp2 = Character.toString(temp);
             head = new Node(temp2, tail);
          }
          else
          {
        	  Node p = head;
        	  Node p2 = p.next;
        	  if (name.compareTo(head.data) < 0) {
        		  head = new Node(name, head);
        		  char temp = head.data.charAt(0);
                  String temp2 = Character.toString(temp);
                  head = new Node(temp2, head);
               }
        	  else if (name.compareTo(tail.data) > 0) {
        		  tail.next = new Node(name, null);
        		  tail = tail.next;
        		  while (p2 != tail) {
        			  p = p2;
        			  p2 = p2.next;
        		  }
        		char firstL = p2.data.charAt(0);
              	String firstLetter = Character.toString(firstL);
                if (firstLetter.compareTo(p.data) > 0) 
                addLetter(firstLetter);
        		  
        	  }
        	  else if (name.compareTo(head.data) == 0) {
        		  System.out.println("Name is already in list");
              }
             else {
             while (p2 != null) {
 
             if (name.compareTo(p2.data) == 0) {
            	 System.out.println("Name is already in list");
             }
             else if (name.compareTo(p.data) > 0 && name.compareTo(p2.data) < 0) {
            	newNode = new Node(name, p2);
            	p.next = newNode;
            	char firstL = name.charAt(0);
            	String firstLetter = Character.toString(firstL);
                if (firstLetter.compareTo(p.data) > 0) {
               	addLetter(firstLetter);
            	break;
             }
             }  
             p = p.next;
             p2 = p2.next;
             }
             }
             }
          }
      }

   
   
   public void addLetter(String letter)
   {      
	   
      if (head == null) // empty
      {
         head = new Node(letter, null);
         tail = head;
      }
      else
      {
    	  Node p = head;
    	  Node p2 = p.next;
    	  //System.out.println(head.data);
    	 // System.out.println(letter);
    	  if (letter.compareTo(head.data) < 0) {
    		head = new Node(letter, head);
           }
    	  else if (letter.compareTo(tail.data) > 0) {
    		  tail.next = new Node(letter, null);
    		  tail = tail.next;
    	  }
    	  else if (letter.compareTo(head.data) == 0) {
    		System.out.println("Letter is already in list");
          }
    	  else if (letter.compareTo(head.data) > 0 && letter.compareTo(p2.data) < 0) {
    		  newNode = new Node(letter, p2);
    		  p.next = newNode;
    	  }
         else {
         while (p2 != tail) {
             p = p.next;
             p2 = p2.next;
        	// p = p2;
        	// p2 = p2.next;
        //if (p2 == null) break;
        //System.out.println(p2.data); 
       	 // System.out.println(letter);
         if (letter.compareTo(p2.data) == 0) {
        	System.out.println("Letter is already in list");
         }
         if (letter.compareTo(p.data) > 0 && letter.compareTo(p2.data) < 0) {
        	newNode = new Node(letter, p2);
        	p.next = newNode;
        	break;
         }

         }
         }
         }
         }



   public void remove (String name)
   {
	  if (name.length() == 1) //if string is a letter
	      {
	         removeLetter(name);
	      }
	  else
	  {
		  
      if (head == null) // empty
         throw new NoSuchElementException();
         
      if (head == tail) // one node
         head = tail = null;
      else {
          Node p = head;
          Node p2 = p.next;
          Node p3 = p2.next;
          if (name.compareTo(head.data) < 0) {
        	  throw new NoSuchElementException();
          }
          else if (name.compareTo(head.data) == 0 ) {
        	  head = head.next;
          }
          else if (name.compareTo(tail.data) == 0 ) {
        	  while (p2 != tail) {
        		  p = p2;
        		  p2 = p2.next;
        	  }
        	  tail = p;
        	  tail.next = null;
        	  if (tail.data.length() == 1) {
        		  removeLetter(tail.data);
        	  }
        	  
          }
          else {
          while (p3 != null) {
        	  
        	  if (name.compareTo(p2.data) == 0) {
        		  p.next = p3;
        		  p2 = null;
        		  break;
        	  }
        	  else if (name.compareTo(p2.data) < 0) {
        		  throw new NoSuchElementException();
        	  }
        	  if (p.data.length() == 1 && p3.data.length() == 1) {
        		  removeLetter(p.data);
        		  
        	  }
        	  p = p2;
        	  p2 = p3;
        	  p3 = p3.next;
          }
          }
      }
   }
   }
   
   public void removeLetter(String letter)
   {
	      if (head == null) // empty
	         throw new NoSuchElementException();
	         
	      if (head == tail) // one node
	         head = tail = null;
	      else {
	          Node p = head;
	          Node p2 = p.next;
	          Node p3 = p2.next;
	          if (letter.compareTo(head.data) < 0) {
	        	  throw new NoSuchElementException();
	          }
	          else if (letter.compareTo(head.data) == 0 ) {
	        	  head = head.next;
	        	  char temp = head.data.charAt(0);
	        	  String temp2 = Character.toString(temp);
	        	  while (letter.equals(temp2) == true) {
	        		  if (head.next == null) {
	        			  head = tail = null;
	        			  break;
	        		  }
	        		  head = head.next;
	        		  temp = head.data.charAt(0);
		        	  temp2 = Character.toString(temp);
	        	  }
	          }
	          else if (letter.compareTo(tail.data) == 0) {
	        	  while (p2 !=tail) {
	        		  p = p2;
	        		  p2 = p2.next;
	        	  }
	        	  tail = p;
	        	  tail.next = null;
	          }
	          else {
	          while (p3 != null) {

	        	  if (letter.compareTo(p2.data) == 0) {
	        		  p.next = p3;
	        		  p2 = null;
	        		  char temp = p3.data.charAt(0);
		        	  String temp2 = Character.toString(temp);
		        	  while (letter.compareTo(temp2) == 0) {
		        		  if (p3.next == null) {
		        			  p.next = null;
		        			  break;
		        		  }
		        		  p3 = p3.next;
		        		  p.next = p3;
		        		  temp = p3.data.charAt(0);
			        	  temp2 = Character.toString(temp);
		        	  }
	        		  break;
	        	  }
	        	  else if (letter.compareTo(p2.data) < 0) {
	        		  throw new NoSuchElementException();
	        	  }
	        	  p = p2;
	        	  p2 = p3;
	        	  p3 = p3.next;
	          }
	          }
	      }
	   }
   
   public boolean find(String name)
   {
	   int x = 0;
	   if (head == null) // empty
       {
          return false;
       }
       else
       {
     	  Node p = head;
     	  Node p2 = p.next;
     	  if (name.compareTo(head.data) < 0) {
     		  return false;
            }
     	  else if (name.compareTo(head.data) == 0) {
     		  x = 1;
           }
          else {
          while (p2 != null) {
         	 
          if (name.compareTo(p2.data) == 0) {
        	  x = 1;
        	  break;
          }
          else {
        	  x = 0;
          }
          p = p.next;
      	  p2 = p2.next;
          }

          }
       }
	   if (x == 1) {
		   return true;
	   }
	   else {
		   return false;
	   }
		   
   }
   
   public String toString()
   {
      StringBuilder sb = new StringBuilder();
      
      Node p = head;
      while (p != null)
      {
    	 if (p.data.length() > 1) {
    		 sb.append("  ");
    	 }
         sb.append(p.data + " " + "\n");
         p = p.next;
      }
      
      return new String(sb);
   
   }
   
   public String getCommand(String out) {
	   char command = out.charAt(0);
	   String commandS = Character.toString(command);
	   return commandS;
   }
   
   public String getName(String out) {
	   String name = out.substring(2);
	   name = name.replace(" ", "");
	   return name;
   }
   
   

   public static class Node
   {
      String data;
      Node next;
      
      Node(String d, Node n)
      {
         data = d;
         next = n;
      }   
   }

   public static void main(String args[])
   {
      NameList list = new NameList();
    /*  list.add("Bob");
      list.add("Ben");
      list.add("Dan");   
      list.add("Joe");
      
      System.out.println(list);
      
      
      list.remove("Bob");
      list.remove("Joe");
    
      System.out.println(list); */
      
      Scanner input = new Scanner(System.in);
      String out;
      while(input.hasNextLine()){
    	  out = input.nextLine();
    	  if(out.equals("exit")) {
    		  break;
    		  }
    	  String command = (list.getCommand(out));
    	  if (command.equals("S") == true) {
    		  System.out.println(list);
    	  }
    	  else if (command.equals("A") == true) {
    		  list.add(list.getName(out));
    	  }
    	  else if (command.equals("R") == true) {
    		  list.remove(list.getName(out));
    	  }
    	  else if (command.equals("C") == true) {
    		  if (list.find(list.getName(out)) == true) {
    			  System.out.println("Found");
    		  }
    		  else {
    			  System.out.println("Not Found");
    		  }
    	  }
    	  else {
    		  System.out.println("Command not recognized");
    	  }
			
      }
      input.close(); 
   }

}