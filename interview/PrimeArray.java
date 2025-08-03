import java.util.Arrays;
class PrimeArray 
{
	public static void main(String[] args) 
	{
		int[] ar={3,7,5,10,17,25};
		prime(ar);
	}
	public static void prime(int[]ar){
		for(int i=0;i<ar.length;i++){
		if(isPrime(ar[i])){
			System.out.println(ar[i]);
		}}
	}
	public static boolean isPrime(int num){
		if (num <= 1)
            return false;
        for (int den = 2; den <num; den++) {
            if (num % den == 0)
                return false;
        }
        return true;
		
    }
		
}
