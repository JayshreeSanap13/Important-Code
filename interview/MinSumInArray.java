class MinSumInArray 
{
	public static void main(String[] args) 
	{
		int [] ar={5,2,6,1,4};
		int min=Integer.MAX_VALUE,secMin=Integer.MAX_VALUE;
		
		for(int i=0;i<ar.length;i++){
			if(ar[i]<min){
				secMin=min;
				min=ar[i];
			}else if(ar[i]<secMin && ar[i]!=min){
				secMin=ar[i];
			}
		}
		
		int sum = min+secMin;
		System.out.println(sum);
	}
}
