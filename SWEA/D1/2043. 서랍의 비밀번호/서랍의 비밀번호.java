import java.util.Scanner;
import java.io.FileInputStream;

class Solution
{
	public static void main(String args[]) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		int T = sc.nextInt();
        int S = sc.nextInt();
		
        int count = 0;
        while(S<=T){
        	count++;
            S++;
        }
        
        System.out.println(count);

	}
}