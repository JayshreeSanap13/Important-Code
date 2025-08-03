class PrimeNum 
{
	public static void main(String[] args) 
	{
		int num=7;
		if(isPrime(num)){
			System.out.println("prime number");}
			else{
			System.out.println("not prime number");
			}
		}
	
		public static boolean isPrime(int num){
		
		if(num<=1){
			return false;}
			for(int den=2;den<num;den++){
				if(num%den==0){
					return false;}
			}
			return true;
	}
	
}

