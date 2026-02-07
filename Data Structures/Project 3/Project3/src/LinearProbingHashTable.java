//Sean Murphy Project 3 for Data Structures with Greg Ozbirn
// I know that this isn't even close to working, and I am sorry

import java.util.Scanner;

public class LinearProbingHashTable<K,V>{
	private static class Entry<K,V>{
		@SuppressWarnings("unchecked")
		K key;
		V value;
		Entry(K key, V value){
			this.key = key;
			this.value = value;	
			//Entry<K,V> table[];
			//table = new Entry[size];
		}

		//int size = 7;
		//Entry<K,V> table[] = new Entry[size];
	}
	//@SuppressWarnings("unchecked")
	//Entry<K,V> table[] = new Entry[size];
	int size = 7;
	LinearProbingHashTable.Entry<K,V> table[] = new LinearProbingHashTable.Entry[size];
	
	public boolean put(K key, V value) {
		int i = hash(key);
		if (table[i] == null) {
		table[i] = new Entry(key, value);
		return true;
		}
		else if (table[i] != null) {
			while (table[i] != null) {
				if (table[i] == new Entry(key,value)) {
					return false;
				}
				i++;
			}
			table[i] = new Entry(key, value);
		}
		return true;
	}
	
	private int hash(K key) {
		int keyInt = (Integer) key;
		int hash = keyInt % table.length;
		return hash;
	}
	
	public V get(K key) {
		int i = hash(key);
		return table[i].value;
	}
	
	public boolean delete(K key) {
		
	}
	
	public Set<K> keySet(){
		
	}
	
	private void rehash() {
		
	}
	
	public String toString() {
		
	}
	
	public String getCommand(String out) {
		char command = out.charAt(0);
		String commandS = Character.toString(command);
		return commandS;
	   }
	
	public K getNum(String out) {
		char num = out.charAt(2);
		Integer num2 = Character.getNumericValue(num);
		return (K) num2;
	}
	   
	public V getName(String out) {
		String name = out.substring(4);
		name = name.replace(" ", "");
		return (V) name;
	   }
	
	public void main(String args[])
	   {	    
	      Scanner input = new Scanner(System.in);
	      String out;
	      while(input.hasNextLine()){
	    	  out = input.nextLine();
	    	  if(out.equals("exit")) {
	    		  break;
	    		  }
	    	  String command = (getCommand(out));
	    	  if (command.equals("P") == true) {
	    		  if (put(getNum(out), getName(out)) == true) {
	    			  table[hash(getNum(out))] = new LinearProbingHashTable.Entry<K, V>(getNum(out),getName(out));
	    		  }
	    	  }
	    	  else if (command.equals("G") == true) {
	    		  get(getNum(out));
	    	  }
	    	  else if (command.equals("D") == true) {
	    		  delete(getNum(out));
	    	  }
	    	  else if (command.equals("K") == true) {
	    	  }
	    	  else if (command.equals("R") == true) {
	    	  }
	    	  else if (command.equals("S") == true) {
	    	  }
	    	  else {
	    		  System.out.println("Command not recognized");
	    	  }
				
	      }
	      input.close(); 
	   }
}
