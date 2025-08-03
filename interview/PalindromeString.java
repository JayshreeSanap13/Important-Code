import java.util.Scanner;
class PalindromeString 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter string: ");
		String s = sc.next();
		//String s= "abaa";
		int i;
		for(i=0;i<s.length()/2;i++){
			if(s.charAt(i)!=s.charAt(s.length()-1-i)){
				break;
			}
		}
		if(i>=s.length()/2){
			System.out.println("palindrome");
		}
		else{
			System.out.println("Not palindrome");
		}
	}
}
