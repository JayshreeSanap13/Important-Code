class RevString 
{
	public static void main(String[] args) 
	{
		String str = "Jay";
		String revstr = "";
		
		//for(int i=0; i < str.length(); i++){
		//revstr = str.charAt(i)+revstr;
		//}
		
		int i= 0;
		while(i<str.length()){
			revstr = str.charAt(i) +revstr;
			i++;
			}
		
		System.out.println(revstr);
	}
}
