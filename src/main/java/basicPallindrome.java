

public class basicPallindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String string1 ="1001";
		
		StringBuilder string2 = new StringBuilder();
		string2.append(string1);
		if (string2.reverse().toString().equals(string1)) {
			System.out.println("Yes this is a pallindrome ");
		}else {
			System.out.println("No this is not a pallindrome ");
		}
	}

}
