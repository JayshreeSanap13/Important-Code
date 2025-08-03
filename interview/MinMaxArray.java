class MinMaxArray
{
	public static void main(String[] args) 
	{
		int[] ar={1,2,36,4,5};
		max(ar);
		min(ar);
	}
	public static void max(int[]ar){
		int max=Integer.MIN_VALUE;
		for(int i=0;i<ar.length;i++){
			if(ar[i]>max){
				max=ar[i];
			}
		}
		System.out.println(max);
	}
	
	public static void min(int[]ar){
		int min=Integer.MAX_VALUE;
		for(int i=0;i<ar.length;i++){
			if(ar[i]<min){
				min=ar[i];
		}
		}
		System.out.println(min);
		
	}
}
