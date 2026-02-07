import java.util.Scanner;

public class test {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);;
		String out;
		while((out = input.nextLine()) != null ){
			if(out.equals("exit")) {
				break;
			}
			System.out.println(out);
			System.out.println(" Space ");
			
		}
		input.close();
	}
}

