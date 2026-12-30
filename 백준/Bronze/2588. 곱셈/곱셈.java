import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        String b = sc.next();
        
        for(int i = b.length()-1; i>=0; i--){
            int digit = b.charAt(i) - '0';
            System.out.println(a*digit);
        }
        System.out.println(a*Integer.parseInt(b));
    }
}