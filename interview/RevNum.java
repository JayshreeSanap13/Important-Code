import java.util.Scanner;
public class RevNum {
    public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int number=sc.nextInt();
		
		
        //int number = 12345;
        int reverse = 0;

        //for (; number != 0; number = number / 10) {
           // int digit = number % 10;
           // reverse = reverse * 10 + digit;
        //} 
		
	while (number != 0) {
    int digit = number % 10;
    reverse = reverse * 10 + digit;
    number = number / 10;
    }


        System.out.println("Reversed Number: " + reverse);
    }
}
