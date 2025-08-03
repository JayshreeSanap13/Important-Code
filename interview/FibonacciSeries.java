class FibonacciSeries 
{
	public static void main(String[] args) 
	{
		int n=6;
		int first=0,sec=1;

		for(int i=1;i<=n;i++){
			System.out.print(first+" ");
			int next = first+sec;
			first=sec;
			sec=next;
		}
			
	}
}
