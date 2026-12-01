import java.util.Scanner;
/**
 * Write a description of class ConvertToBinary here.
 *
 * @author Nicholas Corsaro
 * @version 11/30/2026
 */
public class ConvertToBinary
{
    public static void main(String[] args){
        Stack s = new Stack();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer in [0, 2147483647] or done to end: ");
        String input = sc.next();
        while(input != "done"){
            int num = Integer.parseInt(input);
            while(num/2 != 0){
                int r = num % 2;
                s.push(r);
                num = num / 2;
            }
        }
        
        
    }
}