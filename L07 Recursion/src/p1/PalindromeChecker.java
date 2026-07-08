package p1;

public class PalindromeChecker {

	public static void main(String[] args) {
		String s1 = "A Man, a plan, a canal, Panama";
		System.out.println(isPalindrome(s1));
	}

	private static boolean isPalindrome(String s) {
		s = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
		// base case
		if (s.length() <= 1) {
			return true;
		} else {
			if (s.charAt(0) != s.charAt(s.length() - 1)) {
				return false;
			}
		}
		return isPalindrome(s.substring(1, s.length() - 1));
	}

}
