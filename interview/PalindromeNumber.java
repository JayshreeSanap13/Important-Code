class PalindromeNumber 
{
	public static void main(String[] args) 
	{
		int num = 222;
		int original=num;
		int rev = 0;
		for(;num!=0;num/=10){
			int digit = num%10;
			rev=rev*10+digit;
			}
			System.out.println(rev);
			if(original==rev){
				System.out.println("Palindrome");
			}else{
				System.out.println("Not Palindrome");
			}
	}
}
