
public class comparetest {
	public static void main(String args[]) {
		String string1 = "Den";
		String string2 = "B";
		int dif = string1.compareTo(string2);
		System.out.println("String1: " + string1 + " String2: " + string2);
		System.out.println(string1.compareTo(string2));
		if (dif == 0) {
			System.out.println("String1 equals String2");
		}
		else if (dif > 0) {
			System.out.println("String1 is greater than String2");
		}
		else if (dif < 0) {
			System.out.println("String1 is less than String2");
		}
		else {
			System.out.println("Error");
		}
	}

}
