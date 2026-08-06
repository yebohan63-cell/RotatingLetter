import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String s = sc.next ();
		
		for	(int i=0;i<s.length();i++){
			char c = s.charAt(i);
			if (!rotatable(c)) {
				System.out.println("NO");
				return;
			}
		}
		System.out.println("YES");
	}
	private static boolean rotatable(char c) {
		if (c=='I' || c=='O' || c=='S' ||c=='H' ||c=='Z' ||c=='X' ||c=='N')
			return true;
		return false;
	}

}
