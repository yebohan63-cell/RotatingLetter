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
	    boolean b1 = c != 'I';
	    boolean b2 = c != 'O';
	    boolean b3 = c != 'S';
	    boolean b4 = c != 'H';
	    boolean b5 = c != 'Z';
	    boolean b6 = c != 'X';
	    boolean b7 = c != 'N';

	    return !(b1 && b2 && b3 && b4 && b5 && b6 && b7);
	}
	}




/*
 * algebra system: {operand, operator}
 * number algebra: {+, -, *, /}
 *     a + b = b + a
 *     (a + b) + c = a + (b + c)
 *     a * (b + c) = a * b + a * c
 *
 * boolean algebra: {{true, false}, {!, &&, ||}}
 *     !!a = a
 *     a && b = b && a;a || b = b || a
 *
 *     (a && b) && c = a && (b && c)
 *     (a || b) || c = a || (b || c)
 *
 *     !(a && b) = !a || !b
 *     !(a || b) = !a && !b
 *
 *     a && (b || c) = (a && b) || (a && c)
 *     a || (b && c) = (a || b) && (a || c)
 */
